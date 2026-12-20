package org.hms.patientservice.service;

import org.hms.patientservice.dto.PatientRequest;
import org.hms.patientservice.dto.PatientResponse;

import java.util.List;

public interface PatientService {

    PatientResponse createPatient(PatientRequest request);

    PatientResponse getPatientById(Long patientId);

    List<PatientResponse> getAllPatients();

    PatientResponse updatePatient(Long patientId, PatientRequest request);

    void deletePatient(Long patientId);
}
