package com.ryanmelopd.job_tracker.service;

import com.ryanmelopd.job_tracker.db.model.CandidatoEntity;
import com.ryanmelopd.job_tracker.db.model.CandidaturaEntity;
import com.ryanmelopd.job_tracker.db.model.VagaEntity;
import com.ryanmelopd.job_tracker.db.model.enums.Status;
import com.ryanmelopd.job_tracker.db.model.enums.StatusCandidatura;
import com.ryanmelopd.job_tracker.db.repository.CandidatoRepository;
import com.ryanmelopd.job_tracker.db.repository.CandidaturaRepository;
import com.ryanmelopd.job_tracker.db.repository.VagaRepository;
import com.ryanmelopd.job_tracker.dto.request.CandidaturaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.CandidaturaResponseDto;
import com.ryanmelopd.job_tracker.exception.EntidadeNaoEncontradaException;
import com.ryanmelopd.job_tracker.exception.RegraDeNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidaturaService {
    private final CandidaturaRepository candidaturaRepository;
    private final CandidatoRepository candidatoRepository;
    private final VagaRepository vagaRepository;

    public CandidaturaResponseDto registrar(CandidaturaRequestDto candidaturaRequestDto) {
        CandidatoEntity candidato = candidatoRepository.findById(candidaturaRequestDto.candidatoId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Candidato não encontrado"));

        VagaEntity vaga = vagaRepository.findById(candidaturaRequestDto.vagaId())
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Vaga não encontrada"));

        if (vaga.getStatus() != Status.ABERTA) {
            throw new RegraDeNegocioException("A vaga está fechada");
        }

        if (candidaturaRepository.existsByCandidatoIdAndVagaId(candidato.getId(), vaga.getId())) {
            throw new RegraDeNegocioException("Candidato já se candidatou a essa vaga");
        }

        CandidaturaEntity candidatura = CandidaturaEntity.builder()
                .candidato(candidato)
                .vaga(vaga)
                .dataCandidatura(LocalDate.now())
                .status(StatusCandidatura.ENVIADA)
                .observacoes(candidaturaRequestDto.observacoes())
                .build();

        return CandidaturaResponseDto.fromEntity(candidaturaRepository.save(candidatura));
    }

    public List<CandidaturaResponseDto> listarTodas() {
        return candidaturaRepository.findAll()
                .stream()
                .map(CandidaturaResponseDto::fromEntity)
                .toList();
    }

    public CandidaturaResponseDto buscarPorId(Long id) {
        return CandidaturaResponseDto.fromEntity(buscarEntidade(id));
    }

    public void atualizarStatus(Long id, StatusCandidatura status) {
        CandidaturaEntity candidatura = buscarEntidade(id);

        if (status == StatusCandidatura.ENVIADA) {
            throw new RegraDeNegocioException("Não é possível voltar para ENVIADA");
        }

        candidatura.setStatus(status);
        candidaturaRepository.save(candidatura);
    }

    public void cancelar(Long id) {
        candidaturaRepository.delete(buscarEntidade(id));
    }

    private CandidaturaEntity buscarEntidade(Long id) {
        return candidaturaRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Candidatura não encontrada"));
    }
}