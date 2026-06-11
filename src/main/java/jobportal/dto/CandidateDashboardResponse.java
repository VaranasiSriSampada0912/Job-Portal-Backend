package jobportal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CandidateDashboardResponse {

    private long totalApplications;

    private long shortlisted;

    private long rejected;

    private long applied;
}