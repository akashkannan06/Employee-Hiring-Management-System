package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.JobApplication;

public interface JobApplicationService {

    JobApplication create(JobApplication jobApplication);

    List<JobApplication> getAll();

    JobApplication getById(Long id);

    JobApplication update(Long id, JobApplication jobApplication);

    void delete(Long id);
}
