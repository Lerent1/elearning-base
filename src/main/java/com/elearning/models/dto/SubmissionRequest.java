package com.elearning.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionRequest {
    private String submissionFile;
    private String status; // DRAFT or PENDING (defaults to PENDING if null or not specified as DRAFT)
}
