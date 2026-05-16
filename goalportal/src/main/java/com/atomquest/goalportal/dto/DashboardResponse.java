package com.atomquest.goalportal.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResponse {

    private Long totalGoals;

    private Long approvedGoals;

    private Long pendingGoals;

    private Long totalCheckins;

    private Double averageProgress;
}