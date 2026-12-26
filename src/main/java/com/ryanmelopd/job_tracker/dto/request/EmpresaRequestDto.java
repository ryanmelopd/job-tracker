package com.ryanmelopd.job_tracker.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EmpresaRequestDto(
        @NotBlank String nome,
        @NotBlank String cnpj,
        @NotBlank @Email String email,
        @NotBlank String site,
        @NotBlank String cidade,
        @NotBlank String setor
) {
}