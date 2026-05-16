package com.atomquest.goalportal.controller;

import com.atomquest.goalportal.entity.Goal;
import com.atomquest.goalportal.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goals")
@CrossOrigin
public class GoalController {

    @Autowired
    private GoalService goalService;

    @PostMapping
    public Goal createGoal(@RequestBody Goal goal) {
        return goalService.saveGoal(goal);
    }

    @GetMapping
    public List<Goal> getGoals() {
        return goalService.getAllGoals();
    }
    @PutMapping("/approve/{id}")
    public Goal approveGoal(@PathVariable Long id) {
        return goalService.approveGoal(id);
    }

    @PutMapping("/reject/{id}")
    public Goal rejectGoal(@PathVariable Long id) {
        return goalService.rejectGoal(id);
    }
}