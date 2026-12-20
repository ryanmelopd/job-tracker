package com.ryanmelopd.job_tracker.db.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "candidato")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CandidatoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nome;
    @NotBlank @Email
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
