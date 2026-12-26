package com.ryanmelopd.job_tracker.controller;

import com.ryanmelopd.job_tracker.dto.request.CandidatoRequestDto;
import com.ryanmelopd.job_tracker.dto.response.CandidatoResponseDto;
import com.ryanmelopd.job_tracker.service.CandidatoService;
import com.ryanmelopd.job_tracker.dto.response.CandidaturaResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidatos")
@RequiredArgsConstructor
public class CandidatoController {
    private final CandidatoService candidatoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CandidatoResponseDto registrar(@RequestBody @Valid CandidatoRequestDto dto) {
        return candidatoService.registrar(dto);
    }

    @GetMapping("/{id}")
    public CandidatoResponseDto buscarPorId(@PathVariable Long id) {
        return candidatoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable Long id, @RequestBody @Valid CandidatoRequestDto dto) {
        candidatoService.atualizar(id, dto);
    }

    @GetMapping
    public List<CandidatoResponseDto> listarTodos() {
        return candidatoService.listarTodos();
    }

    @GetMapping("/{id}/candidaturas")
    public List<CandidaturaResponseDto> listarCandidaturas(@PathVariable Long id) {
        return candidatoService.listarCandidaturas(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        candidatoService.deletar(id);
    }
}