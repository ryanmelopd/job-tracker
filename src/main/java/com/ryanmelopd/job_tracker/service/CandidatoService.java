package com.ryanmelopd.job_tracker.service;

import com.ryanmelopd.job_tracker.db.model.CandidatoEntity;
import com.ryanmelopd.job_tracker.db.repository.CandidatoRepository;
import com.ryanmelopd.job_tracker.db.repository.CandidaturaRepository;
import com.ryanmelopd.job_tracker.dto.request.CandidatoRequestDto;
import com.ryanmelopd.job_tracker.dto.response.CandidatoResponseDto;
import com.ryanmelopd.job_tracker.dto.response.CandidaturaResponseDto;
import com.ryanmelopd.job_tracker.exception.EntidadeNaoEncontradaException;
import com.ryanmelopd.job_tracker.exception.RegraDeNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidatoService {
    private final CandidatoRepository candidatoRepository;
    private final CandidaturaRepository candidaturaRepository;

    public CandidatoResponseDto registrar(CandidatoRequestDto candidatoRequestDto) {
        if (candidatoRepository.existsByEmail(candidatoRequestDto.email())) {
            throw new RegraDeNegocioException("E-mail já cadastrado");
        }

        CandidatoEntity candidato = CandidatoEntity.builder()
                .nome(candidatoRequestDto.nome())
                .email(candidatoRequestDto.email())
                .telefone(candidatoRequestDto.telefone())
                .cidade(candidatoRequestDto.cidade())
                .linkedin(candidatoRequestDto.linkedin())
                .resumo(candidatoRequestDto.resumo())
                .build();

        CandidatoEntity salvo = candidatoRepository.save(candidato);

        return CandidatoResponseDto.fromEntity(salvo);
    }

    public List<CandidatoResponseDto> listarTodos() {
        return candidatoRepository.findAll()
                .stream()
                .map(CandidatoResponseDto::fromEntity)
                .toList();
    }

    public CandidatoResponseDto buscarPorId(Long id) {
        return CandidatoResponseDto.fromEntity(buscarEntidade(id));
    }

    public void atualizar(Long id, CandidatoRequestDto candidatoRequestDto) {
        CandidatoEntity candidato = buscarEntidade(id);

        if (candidatoRepository.existsByEmailAndIdNot(candidatoRequestDto.email(), id)) {
            throw new RegraDeNegocioException("E-mail já cadastrado");
        }

        candidato.setNome(candidatoRequestDto.nome());
        candidato.setEmail(candidatoRequestDto.email());
        candidato.setTelefone(candidatoRequestDto.telefone());
        candidato.setCidade(candidatoRequestDto.cidade());
        candidato.setLinkedin(candidatoRequestDto.linkedin());
        candidato.setResumo(candidatoRequestDto.resumo());

        candidatoRepository.save(candidato);
    }

    public void deletar(Long id) {
        CandidatoEntity candidato = buscarEntidade(id);

        if (candidaturaRepository.existsByCandidatoId(id)) {
            throw new RegraDeNegocioException("Candidato possui candidaturas e não pode ser removido");
        }

        candidatoRepository.delete(candidato);
    }

    public List<CandidaturaResponseDto> listarCandidaturas(Long id) {
        buscarEntidade(id);

        return candidaturaRepository.findByCandidatoId(id)
                .stream()
                .map(CandidaturaResponseDto::fromEntity)
                .toList();
    }

    private CandidatoEntity buscarEntidade(Long id) {
        return candidatoRepository.findById(id).orElseThrow(() -> new EntidadeNaoEncontradaException("Candidato não encontrado"));
    }
}