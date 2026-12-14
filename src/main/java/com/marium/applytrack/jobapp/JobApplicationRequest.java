package com.marium.applytrack.jobapp;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record JobApplicationRequest(
        @NotBlank @Size(max = 150) String company,
        @NotBlank @Size(max = 150) String roleTitle,
        ApplicationStatus status,
        @Size(max = 150) String jobUrl,
        @Size(max = 150) String location,
        LocalDate appliedDate,
        String notes
){}