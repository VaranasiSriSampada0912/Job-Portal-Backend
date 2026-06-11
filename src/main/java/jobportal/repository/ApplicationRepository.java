package jobportal.repository;

import jobportal.entity.Application;
import jobportal.entity.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {
    boolean existsByUserIdAndJobId(
            Long userId,
            Long jobId);
    List<Application> findByJobId(Long jobId);
    List<Application> findByUserId(Long userId);
    long countByStatus(ApplicationStatus status);
    long countByUserId(Long userId);

    long countByUserIdAndStatus(
            Long userId,
            ApplicationStatus status);
}