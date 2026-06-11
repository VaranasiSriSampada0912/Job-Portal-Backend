package jobportal.controller;

import jobportal.dto.JobRequest;
import jobportal.entity.Job;
import jobportal.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;
    @PostMapping
    @PreAuthorize("hasRole('RECRUITER')")
    public String createJob(
            @RequestBody JobRequest request){

        return jobService.createJob(request);
    }
    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }
    @GetMapping("/location/{location}")
    public List<Job> getJobsByLocation(
            @PathVariable String location){

        return jobService
                .searchByLocation(location);
    }

    @GetMapping("/title/{keyword}")
    public List<Job> getJobsByTitle(
            @PathVariable String keyword){

        return jobService
                .searchByTitle(keyword);
    }

    @GetMapping("/company/{company}")
    public List<Job> getJobsByCompany(
            @PathVariable String company){

        return jobService
                .searchByCompany(company);
    }
    @GetMapping("/search")
    public Page<Job> searchJobs(

            @RequestParam(required = false)
            String keyword,

            @RequestParam(required = false)
            String location,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "id")
            String sortBy){

        return jobService.searchJobsPaged(
                keyword,
                location,
                page,
                size,
                sortBy);
    }
}