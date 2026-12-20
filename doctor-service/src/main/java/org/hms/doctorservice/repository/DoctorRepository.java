package org.hms.doctorservice.repository;

import org.hms.doctorservice.entity.Doctor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @EntityGraph(attributePaths = "availability")
    Optional<Doctor> findWithAvailabilityByDoctorId(Long doctorId);

    Page<Doctor> findByNameContainingIgnoreCaseOrSpecializationContainingIgnoreCase(
            String name,
            String specialization,
            Pageable pageable
    );
}
