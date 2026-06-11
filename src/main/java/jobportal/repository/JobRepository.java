package jobportal.repository;

import jobportal.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface JobRepository
        extends JpaRepository<Job,Long> {
    List<Job> findByLocationContainingIgnoreCase(String location);

    List<Job> findByTitleContainingIgnoreCase(String keyword);

    List<Job> findByCompanyContainingIgnoreCase(String company);
    @Query("""
       SELECT j FROM Job j
       WHERE
       (:keyword IS NULL OR LOWER(j.title)
       LIKE LOWER(CONCAT('%', :keyword, '%')))
       AND
       (:location IS NULL OR LOWER(j.location)
       LIKE LOWER(CONCAT('%', :location, '%')))
       """)
    Page<Job> searchJobs(
            @Param("keyword") String keyword,
            @Param("location") String location,
            Pageable pageable);
    long count();
}