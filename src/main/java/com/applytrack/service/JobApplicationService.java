package com.applytrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.applytrack.entity.JobApplication;
import com.applytrack.repository.JobApplicationRepository;
import com.applytrack.exception.ResourceNotFoundException;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    // Get all job applications
    public List<JobApplication> getAllApplications() {
        return repository.findAll();
    }

    // Get one application by ID
    public JobApplication getApplicationById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Job application not found with id: " + id));
    }

    // Create a new application
    public JobApplication createApplication(JobApplication application) {
        return repository.save(application);
    }

    // Update an existing application
    public JobApplication updateApplication(
            Long id,
            JobApplication updatedApplication) {

        JobApplication existingApplication = getApplicationById(id);

        existingApplication.setCompanyName(
                updatedApplication.getCompanyName());

        existingApplication.setRole(
                updatedApplication.getRole());

        existingApplication.setStatus(
                updatedApplication.getStatus());

        existingApplication.setLocation(
                updatedApplication.getLocation());

        existingApplication.setAppliedDate(
                updatedApplication.getAppliedDate());

        return repository.save(existingApplication);
    }

    // Delete an application
    public void deleteApplication(Long id) {

        JobApplication existingApplication = getApplicationById(id);

        repository.delete(existingApplication);
    }

    // Filter applications by status
    public List<JobApplication> getApplicationsByStatus(String status) {
        return repository.findByStatusIgnoreCase(status);
    }
}