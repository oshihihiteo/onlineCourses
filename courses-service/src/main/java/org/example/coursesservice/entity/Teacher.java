package org.example.coursesservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "teachers", schema = "online_courses")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "qualification")
    private String qualification;
    @Column(name = "stage")
    private Integer stage;
    @Column(name = "specialization")
    private String specialization;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User userId;

    @OneToMany(mappedBy = "teacherId", fetch = FetchType.EAGER)
    private List<Discipline> disciplineList;
}
