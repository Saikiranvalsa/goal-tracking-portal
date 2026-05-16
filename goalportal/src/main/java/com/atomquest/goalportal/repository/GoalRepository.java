package com.atomquest.goalportal.repository;

import com.atomquest.goalportal.entity.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoalRepository extends JpaRepository<Goal, Long> {

    Long countByApproved(Boolean approved);
}