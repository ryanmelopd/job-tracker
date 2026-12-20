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
@Table(name = "empresa")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class EmpresaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nome;
    @NotBlank
    private String cnpj;
    @NotBlank @Email
    private String email;
    @NotBlank
    private String site;
    @NotBlank
    private String cidade;
    @NotBlank
    private String setor;
    @OneToMany(mappedBy = "vaga")
    private List<VagaEntity> vagas;
}
