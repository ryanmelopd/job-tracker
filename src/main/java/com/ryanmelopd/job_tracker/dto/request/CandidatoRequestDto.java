package com.ryanmelopd.job_tracker.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CandidatoRequestDto(
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotBlank String telefone,
        @NotBlank String cidade,
        String linkedin,
        @NotBlank String resumo
) {
}