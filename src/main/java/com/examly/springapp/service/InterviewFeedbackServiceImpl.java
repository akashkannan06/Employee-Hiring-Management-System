package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {

    @Autowired
    private InterviewFeedbackRepository repository;

    @Override
    public InterviewFeedback addFeedback(InterviewFeedback feedback) {
        return repository.save(feedback);
    }

    @Override
    public List<InterviewFeedback> getAllFeedbacks() {
        return repository.findAll();
    }

    @Override
    public InterviewFeedback getFeedbackById(Long id) {
        Optional<InterviewFeedback> data = repository.findById(id);
        return data.orElse(null);
    }

    @Override
    public InterviewFeedback updateFeedback(Long id, InterviewFeedback updated) {
        Optional<InterviewFeedback> data = repository.findById(id);
        if (data.isEmpty()) {
            return null;
        }

        InterviewFeedback f = data.get();
        f.setContent(updated.getContent());
        f.setIsInternal(updated.getIsInternal());
        f.setInterviewRound(updated.getInterviewRound());

        return repository.save(f);
    }

    @Override
    public List<InterviewFeedback> getFeedbacksByApplication(Long appId) {
        return repository.findAll();
    }
}
