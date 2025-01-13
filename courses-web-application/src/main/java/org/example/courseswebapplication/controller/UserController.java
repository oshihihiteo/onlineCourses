package org.example.courseswebapplication.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.UserRestClient;
import org.example.courseswebapplication.entity.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class UserController {


    private final UserRestClient userRestClient;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String authenticateUser(@RequestParam String login, @RequestParam String password, HttpSession session, Model model) {
        try {
            UserToken token = userRestClient.authenticate(login, password);
            session.setAttribute("token", token.getToken());
            session.setAttribute("role", token.getRole());
            return "redirect:/profile";
        } catch (Exception e) {
            model.addAttribute("error", "Логин или пароль введён неверно!");
            return "login";
        }
    }

    @GetMapping("/profile")
    public String getProfile(Model model) {
        UserProfileDTO user = this.userRestClient.getProfile();
        model.addAttribute("user", user);
        return "user-profile";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "registration";}

    @PostMapping("/register")
    public String register(UserDataDTO dto, HttpSession session, Model model){
        this.userRestClient.register(dto.name(), dto.patronymic(), dto.surname(),
                dto.login(), dto.email(), dto.password(), dto.phoneNumber(),
                dto.passportSeries(), dto.passportNumber(), dto.issuedBy(),
                dto.issuedDate(), dto.region(), dto.city(), dto.street(),
                dto.houseNumber(), dto.littera());
        UserToken token = this.userRestClient.authenticate(dto.login(), dto.password());
        session.setAttribute("token", token.getToken());
        session.setAttribute("role", token.getRole());
        return "redirect:/profile";
    }

    @GetMapping("/profile/edit")
    public String editProfileForm(Model model) {
        UserDataDTO user = userRestClient.getUserAllData();
        model.addAttribute("user", user);
        return "edit-profile";
    }

    @PostMapping("/profile/edit")
    public String editProfile(@ModelAttribute UserDataDTO dto, HttpSession session){
        System.out.println("Ноые данные: " + dto);
        this.userRestClient.editUser(dto.name(), dto.patronymic(), dto.surname(),
                dto.login(), dto.email(), dto.password(), dto.phoneNumber(),
                dto.passportSeries(), dto.passportNumber(), dto.issuedBy(),
                dto.issuedDate(), dto.region(), dto.city(), dto.street(),
                dto.houseNumber(), dto.littera());
        UserToken token = this.userRestClient.authenticate(dto.login(), dto.password());
        session.setAttribute("token", token.getToken());
        session.setAttribute("role", token.getRole());
        return "redirect:/profile";
    }

    @PostMapping("profile/delete")
    public String deleteUser(){
        this.userRestClient.deleteUser();
        return "redirect:/login";
    }

}
