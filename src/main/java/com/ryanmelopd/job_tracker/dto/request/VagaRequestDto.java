package com.ryanmelopd.job_tracker.dto.request;

import com.ryanmelopd.job_tracker.db.model.enums.Modalidade;
import com.ryanmelopd.job_tracker.db.model.enums.Nivel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VagaRequestDto(
        @NotBlank String titulo,
        @NotBlank String descricao,
        @NotNull Modalidade modalidade,
        @NotNull Nivel nivel,
        @NotNull Long empresaId
) {
}