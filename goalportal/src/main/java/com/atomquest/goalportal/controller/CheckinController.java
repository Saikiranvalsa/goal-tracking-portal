package com.atomquest.goalportal.controller;

import com.atomquest.goalportal.entity.Checkin;
import com.atomquest.goalportal.service.CheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checkins")
@CrossOrigin
public class CheckinController {

    @Autowired
    private CheckinService checkinService;

    @PostMapping
    public Checkin createCheckin(@RequestBody Checkin checkin) {
        return checkinService.saveCheckin(checkin);
    }

    @GetMapping
    public List<Checkin> getCheckins() {
        return checkinService.getAllCheckins();
    }
}