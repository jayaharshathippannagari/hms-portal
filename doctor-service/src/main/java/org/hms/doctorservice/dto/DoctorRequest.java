package org.hms.doctorservice.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.util.List;

public record DoctorRequest(
        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        String email,

        @NotBlank(message = "Specialization is required")
        String specialization,

        @NotNull(message = "Experience is required")
        @PositiveOrZero(message = "Experience must be zero or greater")
        Integer experience,

        @NotNull(message = "Consultation fee is required")
        @DecimalMin(value = "0.0", message = "Consultation fee must be zero or greater")
        @Digits(integer = 8, fraction = 2, message = "Consultation fee must have at most 2 decimal places")
        BigDecimal consultationFee,

        Boolean active,

        List<@NotNull @Valid DoctorAvailabilityRequest> availability
) {
}
