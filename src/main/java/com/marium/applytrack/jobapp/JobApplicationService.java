package com.marium.applytrack.jobapp;

import com.marium.applytrack.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repo;

    public JobApplicationService(JobApplicationRepository repo) {
        this.repo = repo;
    }

    public List<JobApplicationResponse> list(User user, ApplicationStatus status) {
        List<JobApplication> apps = (status == null)
                ? repo.findAllByUserIdOrderByCreatedAtDesc(user.getId())
                : repo.findAllByUserIdAndStatusOrderByCreatedAtDesc(user.getId(), status);
        return apps.stream().map(JobApplicationResponse::from).toList();
    }

    public JobApplicationResponse get(User user, Long id) {
        return JobApplicationResponse.from(findOwned(user, id));
    }

    @Transactional
    public JobApplicationResponse create(User user, JobApplicationRequest r) {
        JobApplication app = new JobApplication(user, r.company().trim(), r.roleTitle().trim(),
                r.status(), r.jobUrl(), r.location(), r.appliedDate(), r.notes());
        return JobApplicationResponse.from(repo.save(app));
    }

    @Transactional
    public JobApplicationResponse update(User user, Long id, JobApplicationRequest r) {
        JobApplication app = findOwned(user, id);
        app.update(r.company().trim(), r.roleTitle().trim(), r.status(),
                r.jobUrl(), r.location(), r.appliedDate(), r.notes());
        return JobApplicationResponse.from(repo.saveAndFlush(app));
    }

    @Transactional
    public void delete(User user, Long id) {
        repo.delete(findOwned(user, id));
    }

    private JobApplication findOwned(User user, Long id) {
        return repo.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Application not found"));
    }
}