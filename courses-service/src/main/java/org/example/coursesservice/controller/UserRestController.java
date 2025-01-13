package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.TeacherDTO;
import org.example.coursesservice.DTO.UserDataDTO;
import org.example.coursesservice.DTO.UserProfileDTO;
import org.example.coursesservice.auth.JwtService;
import org.example.coursesservice.entity.User;
import org.example.coursesservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class UserRestController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestParam String login, @RequestParam String password) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login, password)
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtService.generateToken(authentication);
        User user = userService.findByLogin(login).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        String role = user.getRole().getName(); // Получаем роль напрямую из сущности User

        return ResponseEntity.ok(Map.of("token", token, "role", role));
    }


    @PostMapping("/register")
    public ResponseEntity<?> register( @RequestBody UserDataDTO registrationDTO) {
        try {
            userService.registerUser(registrationDTO);
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(registrationDTO.getLogin(), registrationDTO.getPassword()));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
            String token = jwtService.generateToken(authentication);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile() {
        String login = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userOptional = userService.findByLogin(login);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            UserProfileDTO userProfileDTO = userService.getUserProfile(user);
            return ResponseEntity.ok(userProfileDTO);
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }

        @GetMapping("/restapi/teachers")
    public List<TeacherDTO> getAllTeachers() {
        return userService.findAllTeachers();
    }

        @PatchMapping("/profile")
    public ResponseEntity<Void> editProfile(@RequestBody UserDataDTO dto){
            String login = SecurityContextHolder.getContext().getAuthentication().getName();
        this.userService.editUser(login, dto);
        return ResponseEntity.noContent().build();
        }

    @GetMapping("/alldata")
    public ResponseEntity<?> getUserAllData() {
        String login = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> userOptional = userService.findByLogin(login);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            UserDataDTO userDataDTO = userService.findAllUserData(user);
            return ResponseEntity.ok(userDataDTO);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
    }

    @DeleteMapping("/profile")
    public ResponseEntity<Void> deleteUser(){
        String login = SecurityContextHolder.getContext().getAuthentication().getName();
        this.userService.deleteUser(login);
        return ResponseEntity.noContent().build();
    }
}


