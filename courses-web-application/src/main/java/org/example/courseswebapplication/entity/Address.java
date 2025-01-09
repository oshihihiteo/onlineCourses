package org.example.courseswebapplication.entity;

import jakarta.persistence.Column;

public record Address(Long id, String region, String city, String street,
                      Integer houseNumber, String littera) {
}
