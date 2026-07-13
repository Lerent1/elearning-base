package com.elearning.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeerReviewResponse {
    private Long id;
    private Long submissionId;
    private Long reviewerId;
    private Integer score;
    private String feedback;
    private String status;
    private LocalDateTime assignedAt;
    private LocalDateTime reviewedAt;
}
