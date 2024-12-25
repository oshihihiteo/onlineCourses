package org.example.courseswebapplication.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "roles", schema = "online_courses")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @OneToMany(mappedBy = "roleId", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<User> users;
}
