package com.atomquest.goalportal.service;

import com.atomquest.goalportal.entity.Checkin;
import com.atomquest.goalportal.entity.Goal;
import com.atomquest.goalportal.repository.CheckinRepository;
import com.atomquest.goalportal.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CheckinService {

    @Autowired
    private CheckinRepository checkinRepository;

    @Autowired
    private GoalRepository goalRepository;

    public Checkin saveCheckin(Checkin checkin) {

        Goal goal =
                goalRepository.findById(
                        checkin.getGoal().getId()
                ).orElseThrow();

        Double target = goal.getTargetValue();

        Double progress =
                (checkin.getAchievement() / target) * 100;

        checkin.setGoal(goal);

        checkin.setProgressPercentage(progress);

        return checkinRepository.save(checkin);
    }

    public List<Checkin> getAllCheckins() {
        return checkinRepository.findAll();
    }
}