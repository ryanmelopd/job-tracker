package com.ryanmelopd.job_tracker.db.repository;

import com.ryanmelopd.job_tracker.db.model.CandidatoEntity;
import com.ryanmelopd.job_tracker.db.model.VagaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VagaRepository extends JpaRepository<CandidatoEntity, Long> {
    List<VagaEntity> findByEmpresaId(Long empresaId);

    boolean existsByEmpresaId(Long empresaId);
}
