package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;

@Service
public class JobPositionServiceImpl implements JobPositionService {

    @Autowired
    private JobPositionRepository repository;

    @Override
    public JobPosition addJobPosition(JobPosition jobPosition) {
        return repository.save(jobPosition);
    }

    @Override
    public List<JobPosition> getAllJobPositions() {
        return repository.findAll();
    }

    @Override
    public JobPosition getJobPositionById(Long id) {
        Optional<JobPosition> data = repository.findById(id);
        return data.orElse(null);
    }

    @Override
    public JobPosition updateJobPosition(Long id, JobPosition updated) {
        Optional<JobPosition> data = repository.findById(id);
        if (data.isEmpty()) {
            return null;
        }

        JobPosition p = data.get();
        p.setPositionTitle(updated.getPositionTitle());
        p.setDescription(updated.getDescription());
        p.setLocation(updated.getLocation());
        p.setExperienceRequired(updated.getExperienceRequired());
        p.setOpenings(updated.getOpenings());

        return repository.save(p);
    }
}
