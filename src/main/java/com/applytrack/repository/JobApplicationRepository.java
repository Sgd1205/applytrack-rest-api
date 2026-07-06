package com.applytrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.applytrack.entity.JobApplication;

public interface JobApplicationRepository
        extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByStatusIgnoreCase(String status);
}