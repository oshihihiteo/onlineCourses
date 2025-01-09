package org.example.courseswebapplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

public record Teacher(Long id, String qualification, Integer stage,
                      String specialization, User userId) {
}
