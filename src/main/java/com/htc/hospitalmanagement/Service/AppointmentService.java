package com.htc.hospitalmanagement.Service;

import com.htc.hospitalmanagement.dto.AppointmentDTO;
import com.htc.hospitalmanagement.Exception.AppointmentNotFoundException;
import com.htc.hospitalmanagement.Exception.DoctorNotFoundException;
import com.htc.hospitalmanagement.Exception.PatientNotFoundException;
import java.util.List;

public interface AppointmentService {
    AppointmentDTO bookAppointment(AppointmentDTO request) throws DoctorNotFoundException, PatientNotFoundException;
    AppointmentDTO updateAppointment(Long appointmentId, AppointmentDTO request) throws AppointmentNotFoundException;
    AppointmentDTO getAppointmentById(Long appointmentId) throws AppointmentNotFoundException;
    List<AppointmentDTO> getAppointmentsByDoctor(Long doctorId);
    List<AppointmentDTO> getAppointmentsByPatient(Long patientId);
    List<AppointmentDTO> getAllAppointments();
    void cancelAppointment(Long appointmentId) throws AppointmentNotFoundException;
    void completeAppointment(Long appointmentId, String diagnosis, String prescription) throws AppointmentNotFoundException;
}
