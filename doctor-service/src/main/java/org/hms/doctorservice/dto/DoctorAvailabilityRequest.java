package org.hms.doctorservice.dto;

import jakarta.validation.constraints.NotNull;
import org.hms.doctorservice.validation.ValidDoctorAvailability;

import java.time.DayOfWeek;
import java.time.LocalTime;

@ValidDoctorAvailability
public record DoctorAvailabilityRequest(
        @NotNull(message = "Day of week is required")
        DayOfWeek dayOfWeek,

        @NotNull(message = "Start time is required")
        LocalTime startTime,

        @NotNull(message = "End time is required")
        LocalTime endTime
) {
}
