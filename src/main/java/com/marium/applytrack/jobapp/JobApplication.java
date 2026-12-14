package com.marium.applytrack.jobapp;

import com.marium.applytrack.user.User;
import jakarta.persistence.*;
        import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 150)
    private String company;

    @Column(name = "role_title", nullable = false, length = 150)
    private String roleTitle;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ApplicationStatus status;

    @Column(name = "job_url", length = 500)
    private String jobUrl;

    @Column(length = 150)
    private String location;

    @Column(name = "applied_date")
    private LocalDate appliedDate;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected JobApplication() {}

    public JobApplication(User user, String company, String roleTitle, ApplicationStatus status,
                          String jobUrl, String location, LocalDate appliedDate, String notes) {
        this.user = user;
        update(company, roleTitle, status, jobUrl, location, appliedDate, notes);
    }

    public void update(String company, String roleTitle, ApplicationStatus status,
                       String jobUrl, String location, LocalDate appliedDate, String notes) {
        this.company = company;
        this.roleTitle = roleTitle;
        this.status = status != null ? status : ApplicationStatus.APPLIED;
        this.jobUrl = jobUrl;
        this.location = location;
        this.appliedDate = appliedDate;
        this.notes = notes;
    }

    @PrePersist
    void onCreate() {
        createdAt = Instant.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public String getCompany() { return company; }
    public String getRoleTitle() { return roleTitle; }
    public ApplicationStatus getStatus() { return status; }
    public String getJobUrl() { return jobUrl; }
    public String getLocation() { return location; }
    public LocalDate getAppliedDate() { return appliedDate; }
    public String getNotes() { return notes; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}