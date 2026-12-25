package com.ryanmelopd.job_tracker.db.repository;

import com.ryanmelopd.job_tracker.db.model.CandidatoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidaturaRepository extends JpaRepository<CandidatoEntity, Integer> {
}
