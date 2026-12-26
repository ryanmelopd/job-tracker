package com.ryanmelopd.job_tracker.dto.response;

import com.ryanmelopd.job_tracker.db.model.CandidaturaEntity;
import com.ryanmelopd.job_tracker.db.model.enums.StatusCandidatura;

import java.time.LocalDate;

public record CandidaturaResponseDto(
        Long id,
        Long candidatoId,
        String candidatoNome,
        Long vagaId,
        String vagaTitulo,
        LocalDate dataCandidatura,
        StatusCandidatura status,
        String observacoes
) {
    public static CandidaturaResponseDto fromEntity(CandidaturaEntity candidatura) {
        return new CandidaturaResponseDto(
                candidatura.getId(),
                candidatura.getCandidato().getId(),
                candidatura.getCandidato().getNome(),
                candidatura.getVaga().getId(),
                candidatura.getVaga().getTitulo(),
                candidatura.getDataCandidatura(),
                candidatura.getStatus(),
                candidatura.getObservacoes()
        );
    }
}