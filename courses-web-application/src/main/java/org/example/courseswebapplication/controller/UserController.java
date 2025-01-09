package org.example.courseswebapplication.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.AuthRestClientImplements;
import org.example.courseswebapplication.client.UserRestClient;
import org.example.courseswebapplication.client.UserRestClientImplements;
import org.example.courseswebapplication.entity.*;
import org.example.courseswebapplication.payload.NewCoursePayload;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class UserController {

    private final UserRestClient userRestClient;
    private final AuthRestClientImplements authRestClient;

    @GetMapping("/profile")
    public String getProfile(Model model) {
        UserProfileDTO user = this.userRestClient.getProfile();
        model.addAttribute("user", user);
        return "user-profile";
    }

    @GetMapping("/register")
    public String registerForm() {return "registration";}

    @PostMapping("/register")
    public String register(UserRegistrationDTO dto, HttpSession session, Model model){
        this.userRestClient.register(dto.name(), dto.patronymic(), dto.surname(),
                dto.login(), dto.email(), dto.password(), dto.phoneNumber(),
                dto.passportSeries(), dto.passportNumber(), dto.issuedBy(),
                dto.issuedDate(), dto.region(), dto.city(), dto.street(),
                dto.houseNumber(), dto.littera());
        UserToken token = this.authRestClient.authenticate(dto.login(), dto.password());
        session.setAttribute("token", token.getToken());
        session.setAttribute("role", token.getRole());
        return "redirect:/profile";
    }
}
