package org.example.courseswebapplication.entity;

import jakarta.persistence.Column;

import java.sql.Date;

public record PassportData(Long id, String passportSeries, String passportNumber,
                           String issuedBy, Date issuedDate){}
