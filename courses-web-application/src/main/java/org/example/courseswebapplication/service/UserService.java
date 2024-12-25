package org.example.courseswebapplication.service;

import lombok.RequiredArgsConstructor;
import org.example.courseswebapplication.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserServiceInterface{
    private final UserRepository userRepository;
}
