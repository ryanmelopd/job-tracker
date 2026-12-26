package com.ryanmelopd.job_tracker.dto.response;

import com.ryanmelopd.job_tracker.db.model.CandidatoEntity;

public record CandidatoResponseDto(
        Long id,
        String nome,
        String email,
        String telefone,
        String cidade,
        String linkedin,
        String resumo
) {
    public static CandidatoResponseDto fromEntity(CandidatoEntity candidato) {
        return new CandidatoResponseDto(
                candidato.getId(),
                candidato.getNome(),
                candidato.getEmail(),
                candidato.getTelefone(),
                candidato.getCidade(),
                candidato.getLinkedin(),
                candidato.getResumo()
        );
    }
}