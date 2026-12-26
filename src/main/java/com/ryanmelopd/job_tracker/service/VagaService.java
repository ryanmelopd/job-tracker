package com.ryanmelopd.job_tracker.service;

import com.ryanmelopd.job_tracker.db.model.EmpresaEntity;
import com.ryanmelopd.job_tracker.db.model.VagaEntity;
import com.ryanmelopd.job_tracker.db.model.enums.Modalidade;
import com.ryanmelopd.job_tracker.db.model.enums.Nivel;
import com.ryanmelopd.job_tracker.db.model.enums.Status;
import com.ryanmelopd.job_tracker.db.repository.CandidaturaRepository;
import com.ryanmelopd.job_tracker.db.repository.EmpresaRepository;
import com.ryanmelopd.job_tracker.db.repository.VagaRepository;
import com.ryanmelopd.job_tracker.dto.request.VagaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.CandidaturaResponseDto;
import com.ryanmelopd.job_tracker.dto.response.VagaResponseDto;
import com.ryanmelopd.job_tracker.exception.EntidadeNaoEncontradaException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VagaService {
    private final VagaRepository vagaRepository;
    private final EmpresaRepository empresaRepository;
    private final CandidaturaRepository candidaturaRepository;

    public VagaResponseDto registrar(VagaRequestDto vagaRequestDto) {
        VagaEntity vaga = VagaEntity.builder()
                .titulo(vagaRequestDto.titulo())
                .descricao(vagaRequestDto.descricao())
                .modalidade(vagaRequestDto.modalidade())
                .nivel(vagaRequestDto.nivel())
                .status(Status.ABERTA)
                .dataPublicacao(LocalDate.now())
                .empresa(buscarEmpresa(vagaRequestDto.empresaId()))
                .build();

        return VagaResponseDto.fromEntity(vagaRepository.save(vaga));
    }

    public List<VagaResponseDto> listarTodas(Status status, Nivel nivel, Modalidade modalidade) {
        // campos nulos são ignorados pelo Example, então cada filtro é opcional
        VagaEntity filtro = VagaEntity.builder()
                .status(status)
                .nivel(nivel)
                .modalidade(modalidade)
                .build();

        return vagaRepository.findAll(Example.of(filtro))
                .stream()
                .map(VagaResponseDto::fromEntity)
                .toList();
    }

    public VagaResponseDto buscarPorId(Long id) {
        return VagaResponseDto.fromEntity(buscarEntidade(id));
    }

    public void atualizar(Long id, VagaRequestDto vagaRequestDto) {
        VagaEntity vaga = buscarEntidade(id);

        vaga.setTitulo(vagaRequestDto.titulo());
        vaga.setDescricao(vagaRequestDto.descricao());
        vaga.setModalidade(vagaRequestDto.modalidade());
        vaga.setNivel(vagaRequestDto.nivel());
        vaga.setEmpresa(buscarEmpresa(vagaRequestDto.empresaId()));

        vagaRepository.save(vaga);
    }

    public void fechar(Long id) {
        VagaEntity vaga = buscarEntidade(id);
        vaga.setStatus(Status.FECHADA);
        vagaRepository.save(vaga);
    }

    public List<CandidaturaResponseDto> listarCandidaturas(Long id) {
        buscarEntidade(id);

        return candidaturaRepository.findByVagaId(id)
                .stream()
                .map(CandidaturaResponseDto::fromEntity)
                .toList();
    }

    private VagaEntity buscarEntidade(Long id) {
        return vagaRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Vaga não encontrada"));
    }

    private EmpresaEntity buscarEmpresa(Long id) {
        return empresaRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Empresa não encontrada"));
    }
}