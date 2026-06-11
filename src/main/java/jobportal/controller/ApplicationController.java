package jobportal.controller;

import jobportal.dto.ApplyJobRequest;
import jobportal.dto.UpdateApplicationStatusRequest;
import jobportal.entity.Application;
import jobportal.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping
    @PreAuthorize("hasRole('CANDIDATE')")
    public String applyJob(
            @RequestBody ApplyJobRequest request){

        return applicationService.applyJob(request);
    }
    @GetMapping("/job/{jobId}")
    public List<Application> getApplicationsByJob(
            @PathVariable Long jobId){

        return applicationService
                .getApplicationsByJob(jobId);
    }
    @GetMapping("/user/{userId}")
    public List<Application> getApplicationsByUser(
            @PathVariable Long userId){

        return applicationService
                .getApplicationsByUser(userId);
    }
    @PutMapping("/{id}/shortlist")
    @PreAuthorize("hasRole('RECRUITER')")
    public String shortlistApplication(
            @PathVariable Long id){

        return applicationService
                .shortlistApplication(id);
    }

    @PutMapping("/{id}/reject")
    @PreAuthorize("hasRole('RECRUITER')")
    public String rejectApplication(
            @PathVariable Long id){

        return applicationService
                .rejectApplication(id);
    }
    @PutMapping("/{applicationId}/status")
    @PreAuthorize("hasRole('RECRUITER')")
    public String updateStatus(

            @PathVariable Long applicationId,

            @RequestBody
            UpdateApplicationStatusRequest request){

        return applicationService
                .updateApplicationStatus(
                        applicationId,
                        request.getStatus());
    }
}