package org.example.coursesservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "passport_datas", schema = "online_courses")
public class PassportData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "passport_series")
    private int passportSeries;
    @Column(name = "passport_number")
    private int passportNumber;
    @Column(name = "issued_by")
    private String issuedBy;
    @Column(name = "issued_date")
    private Date issuedDate;

    @OneToOne(mappedBy = "passportDataId", fetch = FetchType.EAGER)
    private User user;

}
