package org.example.courseswebapplication.client;

import org.example.courseswebapplication.entity.UserProfileDTO;
import org.example.courseswebapplication.entity.UserRegistrationDTO;

import java.sql.Date;

public interface UserRestClient {
    UserProfileDTO getProfile();

    UserRegistrationDTO register(String name, String patronymic, String surname,
                                 String login, String email, String password,
                                 String phoneNumber, String passportSeries,
                                 String passportNumber, String issuedBy, Date issuedDate,
                                 String region, String city, String street, Integer houseNumber,
                                 String littera);
}
