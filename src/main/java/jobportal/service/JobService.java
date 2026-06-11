package jobportal.service;

import jobportal.dto.JobRequest;
import jobportal.entity.Job;
import jobportal.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public String createJob(JobRequest request){

        Job job = Job.builder()
                .title(request.getTitle())
                .company(request.getCompany())
                .location(request.getLocation())
                .description(request.getDescription())
                .build();

        jobRepository.save(job);

        return "Job Created Successfully";
    }
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
    public List<Job> searchByLocation(String location){
        return jobRepository
                .findByLocationContainingIgnoreCase(location);
    }

    public List<Job> searchByTitle(String keyword){
        return jobRepository
                .findByTitleContainingIgnoreCase(keyword);
    }

    public List<Job> searchByCompany(String company){
        return jobRepository
                .findByCompanyContainingIgnoreCase(company);
    }
    public Page<Job> searchJobsPaged(
            String keyword,
            String location,
            int page,
            int size,
            String sortBy){

        Pageable pageable =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(sortBy));

        return jobRepository.searchJobs(
                keyword,
                location,
                pageable);
    }
}
