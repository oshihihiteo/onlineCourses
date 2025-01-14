package org.example.courseswebapplication.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Указываем Spring, что путь к изображениям будет начинаться с "/images"
        // и соответствовать папке на диске "C:/Users/organ/Desktop/Учебное/3 курмс/Базы данных/onlineCourses/images"
        registry.addResourceHandler("/images/**")
                .addResourceLocations("file:///C:/Users/organ/Desktop/Учебное/3 курмс/Базы данных/onlineCourses/images/");
    }
}
