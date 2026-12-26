package com.ryanmelopd.job_tracker.controller;

import com.ryanmelopd.job_tracker.dto.request.CandidaturaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.CandidaturaResponseDto;
import com.ryanmelopd.job_tracker.service.CandidaturaService;
import com.ryanmelopd.job_tracker.dto.request.StatusCandidaturaRequestDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidaturas")
@RequiredArgsConstructor
public class CandidaturaController {
    private final CandidaturaService candidaturaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CandidaturaResponseDto registrar(@RequestBody @Valid CandidaturaRequestDto dto) {
        return candidaturaService.registrar(dto);
    }

    @GetMapping("/{id}")
    public CandidaturaResponseDto buscarPorId(@PathVariable Long id) {
        return candidaturaService.buscarPorId(id);
    }

    @GetMapping
    public List<CandidaturaResponseDto> listarTodas() {
        return candidaturaService.listarTodas();
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizarStatus(@PathVariable Long id, @RequestBody @Valid StatusCandidaturaRequestDto dto) {
        candidaturaService.atualizarStatus(id, dto.status());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@PathVariable Long id) {
        candidaturaService.cancelar(id);
    }
}