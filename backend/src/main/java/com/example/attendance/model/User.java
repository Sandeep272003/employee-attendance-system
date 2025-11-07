package com.example.attendance.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password; // plain for demo; replace with hashing for production
    @Enumerated(EnumType.STRING)
    private Role role;
    // link to employee if needed
    private Long employeeId;
}
