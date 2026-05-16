package com.atomquest.goalportal.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Checkin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String quarter;

    private Double achievement;

    private String employeeComment;

    private String managerComment;

    private String progressStatus;
    private Double progressPercentage;

    @ManyToOne
    @JoinColumn(name = "goal_id")
    private Goal goal;
}