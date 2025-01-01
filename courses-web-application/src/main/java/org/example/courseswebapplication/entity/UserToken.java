package org.example.courseswebapplication.entity;

import lombok.Data;

@Data
public class UserToken {
    private String token;
    private String role;
}