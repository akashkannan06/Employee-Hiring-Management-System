package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.InterviewFeedback;

public interface InterviewFeedbackService {

    InterviewFeedback addFeedback(InterviewFeedback feedback);

    List<InterviewFeedback> getAllFeedbacks();

    InterviewFeedback getFeedbackById(Long id);

    InterviewFeedback updateFeedback(Long id, InterviewFeedback feedback);

    List<InterviewFeedback> getFeedbacksByApplication(Long appId);
}
