package com.htc.hospitalmanagement.Service;

import com.htc.hospitalmanagement.dto.DoctorDTO;
import com.htc.hospitalmanagement.Exception.DoctorNotFoundException;
import java.util.List;

public interface DoctorService {
    DoctorDTO createDoctor(DoctorDTO request, Long userId) throws Exception;
    DoctorDTO updateDoctor(Long doctorId, DoctorDTO request) throws DoctorNotFoundException;
    DoctorDTO getDoctorById(Long doctorId) throws DoctorNotFoundException;
    DoctorDTO getDoctorByUserId(Long userId) throws DoctorNotFoundException;
    List<DoctorDTO> getAllDoctors();
    List<DoctorDTO> getDoctorsBySpecialization(String specialization);
    List<DoctorDTO> getAvailableDoctors();
    void deleteDoctor(Long doctorId) throws DoctorNotFoundException;
}
