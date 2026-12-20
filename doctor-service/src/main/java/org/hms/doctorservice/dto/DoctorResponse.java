package org.hms.doctorservice.dto;

import java.math.BigDecimal;
import java.util.List;

public record DoctorResponse(
        Long doctorId,
        String name,
        String email,
        String specialization,
        Integer experience,
        BigDecimal consultationFee,
        boolean active,
        List<DoctorAvailabilityResponse> availability
) {
}
