package org.example.coursesservice.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDataDTO {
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
