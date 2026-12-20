package org.hms.patientservice.repository;

import org.hms.patientservice.dto.PatientResponse;
import org.hms.patientservice.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByPatientIdAndDeletedAtIsNull(Long patientId);

    @Query("""
            select new org.hms.patientservice.dto.PatientResponse(
                p.patientId, p.name, p.email, p.phone, p.dateOfBirth,
                p.gender, p.address, p.createdAt, p.updatedAt
            )
            from Patient p
            where p.deletedAt is null
            """)
    List<PatientResponse> findAllActiveResponses();
}
