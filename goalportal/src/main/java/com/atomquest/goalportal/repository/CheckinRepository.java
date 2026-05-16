package com.atomquest.goalportal.repository;

import com.atomquest.goalportal.entity.Checkin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CheckinRepository extends JpaRepository<Checkin, Long> {

    @Query("SELECT AVG(c.progressPercentage) FROM Checkin c")
    Double getAverageProgress();
}