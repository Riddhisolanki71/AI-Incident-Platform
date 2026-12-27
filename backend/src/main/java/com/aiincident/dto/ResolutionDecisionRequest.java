package com.aiincident.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResolutionDecisionRequest {
    @NotNull(message = "Approval decision is required")
    private Boolean approved;

    @Size(max = 1000, message = "Feedback must be 1000 characters or fewer")
    private String feedback;
}
