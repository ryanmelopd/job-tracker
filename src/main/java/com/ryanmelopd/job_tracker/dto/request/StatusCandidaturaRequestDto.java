package com.ryanmelopd.job_tracker.dto.request;

import com.ryanmelopd.job_tracker.db.model.enums.StatusCandidatura;
import jakarta.validation.constraints.NotNull;

public record StatusCandidaturaRequestDto(@NotNull StatusCandidatura status) {
}