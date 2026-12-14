package com.marium.applytrack.jobapp;

import java.time.Instant;
import java.time.LocalDate;

public record JobApplicationResponse(
        Long id, String company, String roleTitle, ApplicationStatus status,
        String jobUrl, String location, LocalDate appliedDate, String notes,
        Instant createdAt, Instant updatedAt
) {
    public static JobApplicationResponse from(JobApplication a) {
        return new JobApplicationResponse(
                a.getId(), a.getCompany(), a.getRoleTitle(), a.getStatus(),
                a.getJobUrl(), a.getLocation(), a.getAppliedDate(), a.getNotes(),
                a.getCreatedAt(), a.getUpdatedAt());
    }
}