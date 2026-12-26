package com.ryanmelopd.job_tracker.dto.response;

import com.ryanmelopd.job_tracker.db.model.EmpresaEntity;

public record EmpresaResponseDto(
        Long id,
        String nome,
        String cnpj,
        String email,
        String site,
        String cidade,
        String setor
) {
    public static EmpresaResponseDto fromEntity(EmpresaEntity empresa) {
        return new EmpresaResponseDto(
                empresa.getId(),
                empresa.getNome(),
                empresa.getCnpj(),
                empresa.getEmail(),
                empresa.getSite(),
                empresa.getCidade(),
                empresa.getSetor()
        );
    }
}