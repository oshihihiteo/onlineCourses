package org.example.coursesservice.DTO;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.coursesservice.entity.Address;
import org.example.coursesservice.entity.PassportData;
import org.example.coursesservice.entity.Role;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegistrationDTO {
    private String name;
    private String patronymic;
    private String surname;
    private String login;
    private String email;
    private String password;
    private String phoneNumber;

    private String passportSeries;
    private String passportNumber;
    private String issuedBy;
    private Date issuedDate;

    private String region;
    private String city;
    private String street;
    private Integer houseNumber;
    private String littera;
}
