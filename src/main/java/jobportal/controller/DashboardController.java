package jobportal.controller;

import jobportal.dto.CandidateDashboardResponse;
import jobportal.dto.RecruiterDashboardResponse;
import jobportal.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/recruiter")
    @PreAuthorize("hasRole('RECRUITER')")
    public RecruiterDashboardResponse recruiterDashboard() {

        return dashboardService.recruiterDashboard();
    }
    @GetMapping("/candidate")
    @PreAuthorize("hasRole('CANDIDATE')")
    public CandidateDashboardResponse candidateDashboard() {

        return dashboardService
                .candidateDashboard();
    }
}