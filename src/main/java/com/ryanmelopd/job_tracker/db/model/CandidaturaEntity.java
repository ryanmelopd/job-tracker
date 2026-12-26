package com.ryanmelopd.job_tracker.db.model;

import com.ryanmelopd.job_tracker.db.model.enums.StatusCandidatura;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "candidatura", uniqueConstraints = @UniqueConstraint(columnNames = {"candidato_id", "vaga_id"}))
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Valid
public class CandidaturaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "candidato_id", nullable = false)
    @NotNull
    private CandidatoEntity candidato;
    @ManyToOne
    @JoinColumn(name = "vaga_id", nullable = false)
    @NotNull
    private VagaEntity vaga;
    @NotNull
    private LocalDate dataCandidatura;
    @NotNull @Enumerated(EnumType.STRING)
    private StatusCandidatura status;
    private String observacoes;
}