package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.service.PhotoService;
import org.example.coursesservice.service.UserService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.MediaType;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;


@RestController
@RequestMapping("/uploads")
@RequiredArgsConstructor
public class PhotoRestController {

    private final PhotoService photoService;
    private final UserService userService;

    @PostMapping()
    public ResponseEntity<?> uploadPhoto(@RequestParam("photo") MultipartFile file) {
        try {
            String filePath = photoService.savePhoto(file);
            String login = SecurityContextHolder.getContext().getAuthentication().getName();
            userService.updatePhoto(login, filePath);

            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Photo upload failed", "details", e.getMessage()));
        }
    }

    @GetMapping()
    public ResponseEntity<Resource> getPhoto() {
        String login = SecurityContextHolder.getContext().getAuthentication().getName();
        String filename = userService.getPhoto(login);
        try {
            Path filePath = Paths.get("uploads").resolve(filename);
            String contentType = Files.probeContentType(filePath);
            MediaType mediaType = MediaType.parseMediaType(contentType != null ? contentType : "application/octet-stream");

            Resource resource = new UrlResource(filePath.toUri());

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                    .body(resource);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}
