package com.oop_final.oop_final.trainer;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "trainer")

public class Trainer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
    private String password;
    private String phoneNumber;
    private double salary;
    private boolean gotPaid;
    private double OtHours;

    @Column(updatable = false)
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void beforeCreate(){
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void beforeUpdate(){
        this.updatedAt = LocalDateTime.now();
    }

}
