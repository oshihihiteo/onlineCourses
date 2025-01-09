package org.example.courseswebapplication.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.client.AuthRestClientImplements;
import org.example.courseswebapplication.entity.UserToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class AuthController {
    private final AuthRestClientImplements userRestClient;

    @GetMapping("/login")
    public String loginPage() {
        return "user/login";
    }

    @PostMapping("/login")
    public String authenticateUser(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        try {
            UserToken token = userRestClient.authenticate(username, password);
            session.setAttribute("token", token.getToken());
            session.setAttribute("role", token.getRole());
            return "redirect:/profile";
        } catch (Exception e) {
            model.addAttribute("error", "Invalid username or password");
            return "user/login";
        }
    }
}
