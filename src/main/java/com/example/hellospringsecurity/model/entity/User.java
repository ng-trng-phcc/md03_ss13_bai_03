package com.example.hellospringsecurity.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table (name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String role;

    @Builder.Default
    private boolean enabled = true;
}
