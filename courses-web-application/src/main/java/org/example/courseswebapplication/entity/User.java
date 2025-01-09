package org.example.courseswebapplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

public record User(Long id, String name, String patronymic, String surname,
                   String login, String email, String password, String photo,
                   String phoneNumber, Address addressId, PassportData passportDataId) {
}
