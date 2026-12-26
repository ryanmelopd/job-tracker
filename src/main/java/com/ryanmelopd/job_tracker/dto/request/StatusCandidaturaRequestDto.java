package com.ryanmelopd.job_tracker.dto.request;

import jakarta.validation.constraints.NotNull;

public record StatusCandidaturaRequestDto(
        @NotNull Long candidatoId,
        @NotNull Long vagaId,
        String observacoes
) {
}