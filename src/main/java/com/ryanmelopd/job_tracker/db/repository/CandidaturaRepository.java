package com.ryanmelopd.job_tracker.db.repository;

import com.ryanmelopd.job_tracker.db.model.CandidatoEntity;
import com.ryanmelopd.job_tracker.db.model.CandidaturaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidaturaRepository extends JpaRepository<CandidatoEntity, Long> {
    List<CandidaturaEntity> findByCandidatoId(Long candidatoId);

    List<CandidaturaEntity> findByVagaId(Long vagaId);

    boolean existsByCandidatoId(Long candidatoId);

    boolean existsByCandidatoIdAndVagaId(Long candidatoId, Long vagaId);
}
