package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.UserProfileDTO;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/restapi")
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;
    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userOptional = userService.findByLogin(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            UserProfileDTO userProfileDTO = userService.getUserProfile(user);
            return ResponseEntity.ok(userProfileDTO);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }

}
