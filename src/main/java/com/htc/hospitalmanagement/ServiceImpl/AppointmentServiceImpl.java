package com.htc.hospitalmanagement.ServiceImpl;

import com.htc.hospitalmanagement.Service.AppointmentService;
import com.htc.hospitalmanagement.dto.AppointmentDTO;
import com.htc.hospitalmanagement.Exception.AppointmentNotFoundException;
import com.htc.hospitalmanagement.Exception.DoctorNotFoundException;
import com.htc.hospitalmanagement.Exception.PatientNotFoundException;
import com.htc.hospitalmanagement.model.Appointment;
import com.htc.hospitalmanagement.model.AppointmentStatus;
import com.htc.hospitalmanagement.model.Doctor;
import com.htc.hospitalmanagement.model.Patient;
import com.htc.hospitalmanagement.repository.AppointmentRepository;
import com.htc.hospitalmanagement.repository.DoctorRepository;
import com.htc.hospitalmanagement.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AppointmentServiceImpl implements AppointmentService {
    
    private static final Logger logger = LoggerFactory.getLogger(AppointmentServiceImpl.class);
    
    @Autowired
    private AppointmentRepository appointmentRepository;
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Override
    public AppointmentDTO bookAppointment(AppointmentDTO request) throws DoctorNotFoundException, PatientNotFoundException {
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + request.getDoctorId()));
        
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + request.getPatientId()));
        
        Appointment appointment = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentDate(request.getAppointmentDate())
                .status(AppointmentStatus.SCHEDULED)
                .reason(request.getReason())
                .notes(request.getNotes())
                .build();
        
        Appointment savedAppointment = appointmentRepository.save(appointment);
        logger.info("Appointment booked successfully with ID: {} between doctor {} and patient {}", 
                   savedAppointment.getAppointmentId(), request.getDoctorId(), request.getPatientId());
        return convertToDTO(savedAppointment);
    }
    
    @Override
    public AppointmentDTO updateAppointment(Long appointmentId, AppointmentDTO request) throws AppointmentNotFoundException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found with ID: " + appointmentId));
        
        if (request.getAppointmentDate() != null) appointment.setAppointmentDate(request.getAppointmentDate());
        if (request.getStatus() != null) appointment.setStatus(AppointmentStatus.valueOf(request.getStatus().toUpperCase()));
        if (request.getReason() != null) appointment.setReason(request.getReason());
        if (request.getNotes() != null) appointment.setNotes(request.getNotes());
        
        Appointment updatedAppointment = appointmentRepository.save(appointment);
        return convertToDTO(updatedAppointment);
    }
    
    @Override
    public AppointmentDTO getAppointmentById(Long appointmentId) throws AppointmentNotFoundException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found with ID: " + appointmentId));
        return convertToDTO(appointment);
    }
    
    @Override
    public List<AppointmentDTO> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorDoctorId(doctorId)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentDTO> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientPatientId(patientId)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public void cancelAppointment(Long appointmentId) throws AppointmentNotFoundException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found with ID: " + appointmentId));
        
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }
    
    @Override
    public void completeAppointment(Long appointmentId, String diagnosis, String prescription) throws AppointmentNotFoundException {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found with ID: " + appointmentId));
        
        appointment.setStatus(AppointmentStatus.COMPLETED);
        appointment.setDiagnosis(diagnosis);
        appointment.setPrescription(prescription);
        appointmentRepository.save(appointment);
    }
    
    private AppointmentDTO convertToDTO(Appointment appointment) {
        return AppointmentDTO.builder()
                .appointmentId(appointment.getAppointmentId())
                .doctorId(appointment.getDoctor().getDoctorId())
                .patientId(appointment.getPatient().getPatientId())
                .appointmentDate(appointment.getAppointmentDate())
                .status(appointment.getStatus().toString())
                .reason(appointment.getReason())
                .notes(appointment.getNotes())
                .prescription(appointment.getPrescription())
                .diagnosis(appointment.getDiagnosis())
                .doctorName(appointment.getDoctor().getUser().getFirstName() + " " + appointment.getDoctor().getUser().getLastName())
                .doctorSpecialization(appointment.getDoctor().getSpecialization())
                .patientName(appointment.getPatient().getUser().getFirstName() + " " + appointment.getPatient().getUser().getLastName())
                .createdAt(appointment.getCreatedAt().toString())
                .updatedAt(appointment.getUpdatedAt().toString())
                .build();
    }
}
