package com.htc.hospitalmanagement.Service;

import com.htc.hospitalmanagement.dto.PatientDTO;
import com.htc.hospitalmanagement.Exception.PatientNotFoundException;
import java.util.List;

public interface PatientService {
    PatientDTO createPatient(PatientDTO request, Long userId) throws Exception;
    PatientDTO updatePatient(Long patientId, PatientDTO request) throws PatientNotFoundException;
    PatientDTO getPatientById(Long patientId) throws PatientNotFoundException;
    PatientDTO getPatientByUserId(Long userId) throws PatientNotFoundException;
    List<PatientDTO> getAllPatients();
    void deletePatient(Long patientId) throws PatientNotFoundException;
}
