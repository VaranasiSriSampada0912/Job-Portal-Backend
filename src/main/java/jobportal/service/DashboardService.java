package jobportal.service;

import jobportal.dto.CandidateDashboardResponse;
import jobportal.dto.RecruiterDashboardResponse;
import jobportal.entity.ApplicationStatus;
import jobportal.entity.User;
import jobportal.repository.ApplicationRepository;
import jobportal.repository.JobRepository;
import jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;

    public RecruiterDashboardResponse recruiterDashboard() {

        long totalJobs =
                jobRepository.count();

        long totalApplications =
                applicationRepository.count();

        long shortlisted =
                applicationRepository
                        .countByStatus(
                                ApplicationStatus.SHORTLISTED);

        long rejected =
                applicationRepository
                        .countByStatus(
                                ApplicationStatus.REJECTED);

        return new RecruiterDashboardResponse(
                totalJobs,
                totalApplications,
                shortlisted,
                rejected
        );
    }
    public CandidateDashboardResponse candidateDashboard() {

        String email =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getName();

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        long totalApplications =
                applicationRepository
                        .countByUserId(user.getId());

        long shortlisted =
                applicationRepository
                        .countByUserIdAndStatus(
                                user.getId(),
                                ApplicationStatus.SHORTLISTED);

        long rejected =
                applicationRepository
                        .countByUserIdAndStatus(
                                user.getId(),
                                ApplicationStatus.REJECTED);

        long applied =
                applicationRepository
                        .countByUserIdAndStatus(
                                user.getId(),
                                ApplicationStatus.APPLIED);

        return new CandidateDashboardResponse(
                totalApplications,
                shortlisted,
                rejected,
                applied
        );
    }
}