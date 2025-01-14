package org.example.coursesservice.auth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

@Configuration
public class SecurityBeans {

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // Разрешаем доступ к логину и регистрации для всех

                        .requestMatchers(HttpMethod.POST, "/login", "/register", "/uploads/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/uploads/{filename}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()

                        // Доступ для ADMIN к операциям редактирования и удаления
                        .requestMatchers(HttpMethod.POST, "/restapi/courses/create").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/restapi/courses/*/edit").hasRole("ADMIN") // Только для ADMIN
                        .requestMatchers(HttpMethod.DELETE, "/restapi/courses/*/delete").hasRole("ADMIN") // Только для ADMIN
                        .requestMatchers(HttpMethod.POST, "/restapi/courses/*/request").hasRole("STUDENT")

                        // Доступ для ADMIN к дисциплинам
                        .requestMatchers(HttpMethod.GET, "/restapi/lesson_types").hasRole("TEACHER")
                        .requestMatchers(HttpMethod.GET, "/restapi/groups").hasRole("TEACHER")
                        .requestMatchers(HttpMethod.GET, "/restapi/disciplines/teacher").hasRole("TEACHER")
                        .requestMatchers(HttpMethod.GET, "/restapi/disciplines/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/restapi/disciplines").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/restapi/disciplines/*/edit").hasRole("ADMIN") // Только для ADMIN
                        .requestMatchers(HttpMethod.DELETE, "/restapi/disciplines/*/delete").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/restapi/groups").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.POST, "/restapi/lessons").hasRole("TEACHER")
                        .requestMatchers(HttpMethod.GET, "/restapi/lessons/student").hasRole("STUDENT")
                        .requestMatchers(HttpMethod.GET, "/restapi/lessons/teacher").hasRole("TEACHER")
                        .requestMatchers(HttpMethod.GET, "/restapi/lessons/{id}").hasRole("TEACHER")
                        .requestMatchers(HttpMethod.GET, "/restapi/performances/{id}").hasRole("TEACHER")


                        // Доступ для всех авторизованных пользователей к /restapi/courses и /restapi/courses/{id}
                        .requestMatchers(HttpMethod.GET, "/restapi/courses").authenticated() // Все авторизованные могут смотреть список курсов
                        .requestMatchers(HttpMethod.GET, "/restapi/courses/*").authenticated() // Все авторизованные могут смотреть отдельный курс

                        // Доступ для всех авторизованных пользователей к профилю
                        .requestMatchers(HttpMethod.GET, "/profile").authenticated()
                        .requestMatchers(HttpMethod.PATCH, "/profile").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/profile").authenticated()
                        .requestMatchers(HttpMethod.GET, "/alldata").authenticated()
                        // Все остальные запросы должны быть авторизованы
                        .anyRequest().authenticated()
                )
                // Добавление фильтра JWT
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .formLogin(AbstractHttpConfigurer::disable);

        return http.build();
    }



    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
