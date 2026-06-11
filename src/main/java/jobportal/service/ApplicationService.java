package jobportal.service;

import jobportal.dto.ApplyJobRequest;
import jobportal.entity.*;
import jobportal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;

    public String applyJob(ApplyJobRequest request){

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        String email =
                authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
        Job job = jobRepository
                .findById(request.getJobId())
                .orElseThrow(() ->
                        new RuntimeException("Job not found"));
        if(applicationRepository
                .existsByUserIdAndJobId(
                        user.getId(),
                        request.getJobId())) {

            throw new RuntimeException(
                    "Already Applied");
        }
        Application application =
                Application.builder()
                        .user(user)
                        .job(job)
                        .status(ApplicationStatus.APPLIED)
                        .appliedAt(LocalDateTime.now())
                        .build();

        applicationRepository.save(application);

        return "Applied Successfully";
    }
    public List<Application> getApplicationsByJob(
            Long jobId){

        return applicationRepository
                .findByJobId(jobId);
    }
    public List<Application> getApplicationsByUser(
            Long userId){

        return applicationRepository
                .findByUserId(userId);
    }
    public String shortlistApplication(Long applicationId){

        Application application =
                applicationRepository
                        .findById(applicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Application not found"));

        application.setStatus(
                ApplicationStatus.SHORTLISTED);

        applicationRepository.save(application);

        return "Application Shortlisted";
    }

    public String rejectApplication(Long applicationId){

        Application application =
                applicationRepository
                        .findById(applicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Application not found"));

        application.setStatus(
                ApplicationStatus.REJECTED);

        applicationRepository.save(application);

        return "Application Rejected";
    }
    public String updateApplicationStatus(
            Long applicationId,
            ApplicationStatus status){

        Application application =
                applicationRepository
                        .findById(applicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Application not found"));

        application.setStatus(status);

        applicationRepository.save(application);

        return "Status Updated Successfully";
    }
}