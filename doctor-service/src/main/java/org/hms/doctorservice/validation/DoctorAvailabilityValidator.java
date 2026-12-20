package org.hms.doctorservice.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.hms.doctorservice.dto.DoctorAvailabilityRequest;

public class DoctorAvailabilityValidator
        implements ConstraintValidator<ValidDoctorAvailability, DoctorAvailabilityRequest> {

    @Override
    public boolean isValid(
            DoctorAvailabilityRequest availability,
            ConstraintValidatorContext context
    ) {
        if (availability == null
                || availability.startTime() == null
                || availability.endTime() == null) {
            return true;
        }
        return availability.endTime().isAfter(availability.startTime());
    }
}
