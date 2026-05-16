package com.atomquest.goalportal.service;

import com.atomquest.goalportal.dto.DashboardResponse;
import com.atomquest.goalportal.repository.CheckinRepository;
import com.atomquest.goalportal.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private CheckinRepository checkinRepository;

    public DashboardResponse getDashboardData() {

        Long totalGoals =
                goalRepository.count();

        Long approvedGoals =
                goalRepository.countByApproved(true);

        Long pendingGoals =
                goalRepository.countByApproved(false);

        Long totalCheckins =
                checkinRepository.count();

        Double averageProgress =
                checkinRepository.getAverageProgress();

        return new DashboardResponse(
                totalGoals,
                approvedGoals,
                pendingGoals,
                totalCheckins,
                averageProgress
        );
    }
}