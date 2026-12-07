package com.example.repositorytest;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name="practice_user")
@Getter
public class User {
    protected User() {}
    public User(String name) {
        this.name = name;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

}
