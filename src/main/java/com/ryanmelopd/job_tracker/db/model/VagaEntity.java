package com.ryanmelopd.job_tracker.db.model;

import com.ryanmelopd.job_tracker.db.model.enums.Modalidade;
import com.ryanmelopd.job_tracker.db.model.enums.Nivel;
import com.ryanmelopd.job_tracker.db.model.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "vaga")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Valid
public class VagaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String titulo;
    @NotBlank
    private String descricao;
    @NotNull @Enumerated(EnumType.STRING)
    private Modalidade modalidade;
    @NotNull @Enumerated(EnumType.STRING)
    private Nivel nivel;
    @NotNull @Enumerated(EnumType.STRING)
    private Status status;
    @NotNull
    private LocalDate dataPublicacao;
    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private EmpresaEntity empresa;
}