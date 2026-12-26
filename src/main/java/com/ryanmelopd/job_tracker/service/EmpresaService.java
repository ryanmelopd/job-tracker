package com.ryanmelopd.job_tracker.service;

import com.ryanmelopd.job_tracker.db.model.EmpresaEntity;
import com.ryanmelopd.job_tracker.db.repository.EmpresaRepository;
import com.ryanmelopd.job_tracker.db.repository.VagaRepository;
import com.ryanmelopd.job_tracker.dto.request.EmpresaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.EmpresaResponseDto;
import com.ryanmelopd.job_tracker.dto.response.VagaResponseDto;
import com.ryanmelopd.job_tracker.exception.EntidadeNaoEncontradaException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final VagaRepository  vagaRepository;

    public EmpresaResponseDto registrar(EmpresaRequestDto empresaRequestDto) {
        EmpresaEntity empresa = EmpresaEntity.builder()
                .nome(empresaRequestDto.nome())
                .cnpj(empresaRequestDto.cnpj())
                .email(empresaRequestDto.email())
                .site(empresaRequestDto.site())
                .cidade(empresaRequestDto.cidade())
                .setor(empresaRequestDto.setor())
                .build();

        EmpresaEntity salva = empresaRepository.save(empresa);

        return EmpresaResponseDto.fromEntity(empresa);
    }

    public List<EmpresaEntity> listarTodas() {
        return empresaRepository.findAll();
    }

    public EmpresaEntity buscarPorId(Long id) {
        return empresaRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Entidade não encontrada"));
    }

    public void atualizar(Long id, EmpresaRequestDto empresaRequestDto) {
        EmpresaEntity empresa = empresaRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Entidade não encontrada"));

        empresa.setNome(empresaRequestDto.nome());
        empresa.setCnpj(empresaRequestDto.cnpj());
        empresa.setEmail(empresaRequestDto.email());
        empresa.setSite(empresaRequestDto.site());
        empresa.setCidade(empresaRequestDto.cidade());
        empresa.setSetor(empresaRequestDto.setor());

        empresaRepository.save(empresa);
    }

    public void deletar(Long id) {
        empresaRepository.deleteById(id);
    }

    public List<VagaResponseDto> listarVagas(Long id) {
        if (!vagaRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Empresa não encontrada");
        }

        return vagaRepository.findByEmpresaId(id)
                .stream()
                .map(VagaResponseDto::fromEntity)
                .toList();
    }
}
