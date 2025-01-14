package org.example.coursesservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class PhotoService {

    private final String uploadDir = "C:\\Users\\organ\\Desktop\\Учебное\\3 курмс\\Базы данных\\onlineCourses\\images";

    public String savePhoto(MultipartFile file) throws IOException {
        // Генерируем уникальное имя для файла
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String uniqueFilename = UUID.randomUUID().toString() + extension;

        // Создаём папку, если её нет
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Сохраняем файл
        Path filePath = uploadPath.resolve(uniqueFilename);
        file.transferTo(filePath.toFile());

        // Возвращаем относительный путь к файлу
        return "/images/" + uniqueFilename;
    }
}

