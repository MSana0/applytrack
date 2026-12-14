package com.marium.applytrack.jobapp;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findAllByUserIdOrderByCreatedAtDesc(Long userId);
    Optional<JobApplication> findByIdAndUserId(Long id, Long userId);
    List<JobApplication> findAllByUserIdAndStatusOrderByCreatedAtDesc(Long userId, ApplicationStatus status);
}