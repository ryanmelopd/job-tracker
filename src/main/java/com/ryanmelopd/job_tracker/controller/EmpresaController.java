package com.ryanmelopd.job_tracker.controller;

import com.ryanmelopd.job_tracker.dto.request.EmpresaRequestDto;
import com.ryanmelopd.job_tracker.dto.response.EmpresaResponseDto;
import com.ryanmelopd.job_tracker.service.EmpresaService;
import com.ryanmelopd.job_tracker.dto.response.VagaResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empresas")
@RequiredArgsConstructor
public class EmpresaController {
    private final EmpresaService empresaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmpresaResponseDto registrar(@RequestBody @Valid EmpresaRequestDto dto) {
        return empresaService.registrar(dto);
    }

    @GetMapping("/{id}")
    public EmpresaResponseDto buscarPorId(@PathVariable Long id) {
        return empresaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void atualizar(@PathVariable Long id, @RequestBody @Valid EmpresaRequestDto dto) {
        empresaService.atualizar(id, dto);
    }

    @GetMapping
    public List<EmpresaResponseDto> listarTodas() {
        return empresaService.listarTodas();
    }

    @GetMapping("/{id}/vagas")
    public List<VagaResponseDto> listarVagas(@PathVariable Long id) {
        return empresaService.listarVagas(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        empresaService.deletar(id);
    }
}