package com.ryanmelopd.job_tracker.service;

import com.ryanmelopd.job_tracker.db.model.EmpresaEntity;
import com.ryanmelopd.job_tracker.db.repository.EmpresaRepository;
import com.ryanmelopd.job_tracker.db.repository.VagaRepository;
import com.ryanmelopd.job_tracker.dto.request.EmpresaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.EmpresaResponseDto;
import com.ryanmelopd.job_tracker.dto.response.VagaResponseDto;
import com.ryanmelopd.job_tracker.exception.EntidadeNaoEncontradaException;
import com.ryanmelopd.job_tracker.exception.RegraDeNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final VagaRepository  vagaRepository;

    public EmpresaResponseDto registrar(EmpresaRequestDto empresaRequestDto) {
        if (empresaRepository.existsByCnpj(empresaRequestDto.cnpj())) {
            throw new RegraDeNegocioException("CNPJ já cadastrado");
        }

        EmpresaEntity empresa = EmpresaEntity.builder()
                .nome(empresaRequestDto.nome())
                .cnpj(empresaRequestDto.cnpj())
                .email(empresaRequestDto.email())
                .site(empresaRequestDto.site())
                .cidade(empresaRequestDto.cidade())
                .setor(empresaRequestDto.setor())
                .build();

        EmpresaEntity salva = empresaRepository.save(empresa);

        return EmpresaResponseDto.fromEntity(salva);
    }

    public List<EmpresaResponseDto> listarTodas() {
        return empresaRepository.findAll()
                .stream()
                .map(EmpresaResponseDto::fromEntity)
                .toList();
    }

    public EmpresaResponseDto buscarPorId(Long id) {
        return EmpresaResponseDto.fromEntity(buscarEntidade(id));
    }

    public void atualizar(Long id, EmpresaRequestDto empresaRequestDto) {
        EmpresaEntity empresa = buscarEntidade(id);

        if (empresaRepository.existsByCnpjAndIdNot(empresaRequestDto.cnpj(), id)) {
            throw new RegraDeNegocioException("CNPJ já cadastrado");
        }

        empresa.setNome(empresaRequestDto.nome());
        empresa.setCnpj(empresaRequestDto.cnpj());
        empresa.setEmail(empresaRequestDto.email());
        empresa.setSite(empresaRequestDto.site());
        empresa.setCidade(empresaRequestDto.cidade());
        empresa.setSetor(empresaRequestDto.setor());

        empresaRepository.save(empresa);
    }

    public void deletar(Long id) {
        EmpresaEntity empresa = buscarEntidade(id);

        if (vagaRepository.existsByEmpresaId(id)) {
            throw new RegraDeNegocioException("Empresa possui vagas e não pode ser removida");
        }

        empresaRepository.delete(empresa);
    }

    public List<VagaResponseDto> listarVagas(Long id) {
        if (!empresaRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Empresa não encontrada");
        }

        return vagaRepository.findByEmpresaId(id)
                .stream()
                .map(VagaResponseDto::fromEntity)
                .toList();
    }

    private EmpresaEntity buscarEntidade(Long id) {
        return empresaRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Empresa não encontrada"));
    }
}