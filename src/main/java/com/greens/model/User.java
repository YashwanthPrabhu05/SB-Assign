package com.greens.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")

public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // stored encoded

}
