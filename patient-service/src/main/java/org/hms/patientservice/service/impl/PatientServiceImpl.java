package org.hms.patientservice.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.hms.patientservice.dto.PatientRequest;
import org.hms.patientservice.dto.PatientResponse;
import org.hms.patientservice.entity.Patient;
import org.hms.patientservice.repository.PatientRepository;
import org.hms.patientservice.service.PatientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    @Transactional
    public PatientResponse createPatient(PatientRequest request) {
        Patient patient = new Patient();
        applyRequest(patient, request);
        return toResponse(patientRepository.save(patient));
    }

    @Override
    @Transactional(readOnly = true)
    public PatientResponse getPatientById(Long patientId) {
        return toResponse(findPatient(patientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAllActiveResponses();
    }

    @Override
    @Transactional
    public PatientResponse updatePatient(Long patientId, PatientRequest request) {
        Patient patient = findPatient(patientId);
        applyRequest(patient, request);
        return toResponse(patientRepository.save(patient));
    }

    @Override
    @Transactional
    public void deletePatient(Long patientId) {
        Patient patient = findPatient(patientId);
        patient.archive();
        patientRepository.save(patient);
    }

    private Patient findPatient(Long patientId) {
        return patientRepository.findByPatientIdAndDeletedAtIsNull(patientId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Patient not found with id: " + patientId));
    }

    private static void applyRequest(Patient patient, PatientRequest request) {
        patient.setName(request.name());
        patient.setEmail(request.email());
        patient.setPhone(request.phone());
        patient.setDateOfBirth(request.dateOfBirth());
        patient.setGender(request.gender());
        patient.setAddress(request.address());
    }

    private static PatientResponse toResponse(Patient patient) {
        return new PatientResponse(
                patient.getPatientId(),
                patient.getName(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getDateOfBirth(),
                patient.getGender(),
                patient.getAddress(),
                patient.getCreatedAt(),
                patient.getUpdatedAt()
        );
    }
}
