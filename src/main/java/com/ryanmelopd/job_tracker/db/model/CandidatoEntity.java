package com.ryanmelopd.job_tracker.db.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "candidato")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Valid
public class CandidatoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nome;
    @NotBlank @Email @Column(unique = true)
    private String email;
    @NotBlank
    private String telefone;
    @NotBlank
    private String cidade;
    private String linkedin;
    @NotBlank
    private String resumo;
    @OneToMany(mappedBy = "candidato")
    List<CandidaturaEntity> candidaturas;
}