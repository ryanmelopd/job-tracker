package com.ryanmelopd.job_tracker.db.model;

import com.ryanmelopd.job_tracker.db.model.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "candidatura")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CandidaturaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "candidato_id", nullable = false)
    @NotNull
    CandidatoEntity candidatura;
    @NotNull @NotBlank
    private LocalDate dataCandidatura;
    @NotNull
    private Status status;
    private String observacoes;
}
