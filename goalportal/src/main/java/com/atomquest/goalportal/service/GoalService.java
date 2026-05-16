package com.atomquest.goalportal.service;

import com.atomquest.goalportal.entity.Goal;
import com.atomquest.goalportal.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoalService {

    @Autowired
    private GoalRepository goalRepository;

    public Goal saveGoal(Goal goal) {

        if(goal.getWeightage() < 10) {
            throw new RuntimeException("Minimum weightage should be 10%");
        }

        return goalRepository.save(goal);
    }

    public List<Goal> getAllGoals() {
        return goalRepository.findAll();
    }
    public Goal approveGoal(Long id) {

        Goal goal = goalRepository.findById(id).orElseThrow();

        goal.setApproved(true);

        goal.setLocked(true);

        return goalRepository.save(goal);
    }

    public Goal rejectGoal(Long id) {

        Goal goal = goalRepository.findById(id).orElseThrow();

        goal.setApproved(false);

        goal.setLocked(false);

        return goalRepository.save(goal);
    }
}