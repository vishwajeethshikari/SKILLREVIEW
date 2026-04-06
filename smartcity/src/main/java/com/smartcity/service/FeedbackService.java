package com.smartcity.service;

import com.smartcity.entity.Feedback;
import com.smartcity.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository repo;

    public Feedback save(Feedback f) {
        return repo.save(f);
    }
}