package com.authapi.entities;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    private UUID id = UUID.randomUUID();

    @Column(unique = true)
    private String email;

    private String passwordHash;

    public User(){
    }

    public User(String email, String passwordHash){
        this.email = email;
        this.passwordHash = passwordHash;
    }
}

