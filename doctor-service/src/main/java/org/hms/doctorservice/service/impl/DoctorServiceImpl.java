package org.hms.doctorservice.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.hms.doctorservice.dto.DoctorRequest;
import org.hms.doctorservice.dto.DoctorResponse;
import org.hms.doctorservice.dto.DoctorAvailabilityRequest;
import org.hms.doctorservice.dto.DoctorAvailabilityResponse;
import org.hms.doctorservice.entity.DoctorAvailability;
import org.hms.doctorservice.entity.Doctor;
import org.hms.doctorservice.repository.DoctorRepository;
import org.hms.doctorservice.service.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorServiceImpl(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    @Transactional
    public DoctorResponse createDoctor(DoctorRequest request) {
        Doctor doctor = new Doctor();
        applyRequest(doctor, request);
        if (request.active() != null) {
            doctor.setActive(request.active());
        }
        if (request.availability() != null) {
            applyAvailability(doctor, request.availability());
        }
        return toResponse(doctorRepository.save(doctor));
    }

    @Override
    @Transactional
    public DoctorResponse updateDoctor(Long doctorId, DoctorRequest request) {
        Doctor doctor = findDoctor(doctorId);
        applyRequest(doctor, request);
        if (request.active() != null) {
            doctor.setActive(request.active());
        }
        if (request.availability() != null) {
            applyAvailability(doctor, request.availability());
        }
        return toResponse(doctorRepository.save(doctor));
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long doctorId) {
        return toResponse(findDoctor(doctorId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DoctorResponse> searchDoctors(String query, Pageable pageable) {
        return doctorRepository
                .findByNameContainingIgnoreCaseOrSpecializationContainingIgnoreCase(query, query, pageable)
                .map(DoctorServiceImpl::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorResponse> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(DoctorServiceImpl::toResponse)
                .toList();
    }

    private Doctor findDoctor(Long doctorId) {
        return doctorRepository.findWithAvailabilityByDoctorId(doctorId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Doctor not found with id: " + doctorId));
    }

    private static void applyRequest(Doctor doctor, DoctorRequest request) {
        doctor.setName(request.name());
        doctor.setEmail(request.email());
        doctor.setSpecialization(request.specialization());
        doctor.setExperience(request.experience());
        doctor.setConsultationFee(request.consultationFee());
    }

    private static void applyAvailability(
            Doctor doctor,
            List<DoctorAvailabilityRequest> availabilityRequests
    ) {
        List<DoctorAvailability> availability = availabilityRequests.stream()
                .map(DoctorServiceImpl::toEntity)
                .toList();
        doctor.setAvailability(availability);
    }

    private static DoctorAvailability toEntity(DoctorAvailabilityRequest request) {
        DoctorAvailability availability = new DoctorAvailability();
        availability.setDayOfWeek(request.dayOfWeek());
        availability.setStartTime(request.startTime());
        availability.setEndTime(request.endTime());
        return availability;
    }

    private static DoctorResponse toResponse(Doctor doctor) {
        return new DoctorResponse(
                doctor.getDoctorId(),
                doctor.getName(),
                doctor.getEmail(),
                doctor.getSpecialization(),
                doctor.getExperience(),
                doctor.getConsultationFee(),
                doctor.isActive(),
                doctor.getAvailability()
                        .stream()
                        .map(DoctorServiceImpl::toResponse)
                        .toList()
        );
    }

    private static DoctorAvailabilityResponse toResponse(DoctorAvailability availability) {
        return new DoctorAvailabilityResponse(
                availability.getAvailabilityId(),
                availability.getDayOfWeek(),
                availability.getStartTime(),
                availability.getEndTime()
        );
    }
}
