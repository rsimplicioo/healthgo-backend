package br.com.rsimplicio.healthgobackend.repository;

import br.com.rsimplicio.healthgobackend.model.PatientData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientDataRepository extends JpaRepository<PatientData, Long> {
    // List<PatientData> findByPseudoId(UUID pseudoId);
}