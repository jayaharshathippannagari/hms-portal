package org.hms.patientservice.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record PatientResponse(
        Long patientId,
        String name,
        String email,
        String phone,
        LocalDate dateOfBirth,
        String gender,
        String address,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
