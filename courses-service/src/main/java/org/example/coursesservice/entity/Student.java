package org.example.coursesservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity(name = "student")
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "enrollment_date")
    private Date enrollmentDate;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User userId;

    @OneToOne(mappedBy = "studentId")
    private Group group;

    @OneToMany(mappedBy = "studentId")
    private List<Performance> performance;
}
