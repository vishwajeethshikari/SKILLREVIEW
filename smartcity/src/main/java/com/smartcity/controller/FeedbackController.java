package com.smartcity.controller;

import com.smartcity.entity.Feedback;
import com.smartcity.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin("*")
public class FeedbackController {

    @Autowired
    private FeedbackService service;

    @PostMapping
    public Feedback add(@RequestBody Feedback f) {
        return service.save(f);
    }
}