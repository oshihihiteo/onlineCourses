package org.example.courseswebapplication.entity;

import java.util.List;

public record Course(Long id, String name, String description, Integer price, Integer duration){
}
