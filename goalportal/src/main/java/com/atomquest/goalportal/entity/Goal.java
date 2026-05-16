package com.atomquest.goalportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Goal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private Double targetValue;

    private Double weightage;

    private String status;
    private Boolean approved = false;

    private Boolean locked = false;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}