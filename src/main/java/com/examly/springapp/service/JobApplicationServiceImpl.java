package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationRepository repository;

    @Override
    public JobApplication create(JobApplication jobApplication) {
        return repository.save(jobApplication);
    }

    @Override
    public List<JobApplication> getAll() {
        return repository.findAll();
    }

    @Override
    public JobApplication getById(Long id) {
        Optional<JobApplication> data = repository.findById(id);
        return data.orElse(null);
    }

    @Override
    public JobApplication update(Long id, JobApplication updated) {
        Optional<JobApplication> data = repository.findById(id);
        if (data.isEmpty()) return null;

        JobApplication app = data.get();
        app.setCoverletter(updated.getCoverletter());
        app.setResumeurl(updated.getResumeurl());
        app.setStatus(updated.getStatus());
        app.setPriority(updated.getPriority());
        app.setUserId(updated.getUserId());
        app.setJobPositionId(updated.getJobPositionId());

        return repository.save(app);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
