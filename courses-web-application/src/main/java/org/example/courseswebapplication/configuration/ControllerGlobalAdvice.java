package org.example.courseswebapplication.configuration;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class ControllerGlobalAdvice {

    @ModelAttribute("role")
    public String extractRoleFromToken(HttpSession session) {
        // Извлекаем роль из токена в сессии
        String role = (String) session.getAttribute("role");
        return role;
    }
}

