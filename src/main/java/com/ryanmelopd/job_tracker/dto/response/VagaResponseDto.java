package com.ryanmelopd.job_tracker.dto.response;

import com.ryanmelopd.job_tracker.db.model.VagaEntity;
import com.ryanmelopd.job_tracker.db.model.enums.Modalidade;
import com.ryanmelopd.job_tracker.db.model.enums.Nivel;
import com.ryanmelopd.job_tracker.db.model.enums.Status;

import java.time.LocalDate;

public record VagaResponseDto(
        Long id,
        String titulo,
        String descricao,
        Modalidade modalidade,
        Nivel nivel,
        Status status,
        LocalDate dataPublicacao,
        Long empresaId
) {

    public static VagaResponseDto fromEntity(VagaEntity vaga) {
        return new VagaResponseDto(
                vaga.getId(),
                vaga.getTitulo(),
                vaga.getDescricao(),
                vaga.getModalidade(),
                vaga.getNivel(),
                vaga.getStatus(),
                vaga.getDataPublicacao(),
                vaga.getEmpresa().getId()
        );
    }
}
