package org.example.courseswebapplication.entity;

import java.sql.Date;

public record UserRegistrationDTO(String name, String patronymic, String surname,
                                  String login, String email, String password,
                                  String phoneNumber, String passportSeries,
                                  String passportNumber, String issuedBy, Date issuedDate,
                                  String region, String city, String street, Integer houseNumber,
                                  String littera) { }
