package org.example.coursesservice.service;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceInterface{
    private final UserRepository userRepository;
}
