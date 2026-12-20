package org.hms.doctorservice.service;

import org.hms.doctorservice.dto.DoctorRequest;
import org.hms.doctorservice.dto.DoctorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DoctorService {

    DoctorResponse createDoctor(DoctorRequest request);

    DoctorResponse updateDoctor(Long doctorId, DoctorRequest request);

    DoctorResponse getDoctorById(Long doctorId);

    Page<DoctorResponse> searchDoctors(String query, Pageable pageable);

    List<DoctorResponse> getAllDoctors();
}
