package com.ryanmelopd.job_tracker.controller;

import com.ryanmelopd.job_tracker.dto.request.VagaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.VagaResponseDto;
import com.ryanmelopd.job_tracker.service.VagaService;
import com.ryanmelopd.job_tracker.dto.response.CandidaturaResponseDto;
import com.ryanmelopd.job_tracker.db.model.enums.Modalidade;
import com.ryanmelopd.job_tracker.db.model.enums.Nivel;
import com.ryanmelopd.job_tracker.db.model.enums.Status;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vagas")
@RequiredArgsConstructor
public class VagaController {
    private final VagaService vagaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VagaResponseDto registrar(@RequestBody @Valid VagaRequestDto dto) {
        return vagaService.registrar(dto);
    }

    @GetMapping("/{id}")
    public VagaResponseDto buscarPorId(@PathVariable Long id) {
        return vagaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable Long id, @RequestBody @Valid VagaRequestDto dto) {
        vagaService.atualizar(id, dto);
    }

    @GetMapping
    public List<VagaResponseDto> listarTodas(@RequestParam(required = false) Status status,
                                             @RequestParam(required = false) Nivel nivel,
                                             @RequestParam(required = false) Modalidade modalidade) {
        return vagaService.listarTodas(status, nivel, modalidade);
    }

    @GetMapping("/{id}/candidaturas")
    public List<CandidaturaResponseDto> listarCandidaturas(@PathVariable Long id) {
        return vagaService.listarCandidaturas(id);
    }

    @PatchMapping("/{id}/fechar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void fechar(@PathVariable Long id) {
        vagaService.fechar(id);
    }
}