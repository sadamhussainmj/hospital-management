package com.htc.hospitalmanagement.Controller;

import com.htc.hospitalmanagement.Service.AppointmentService;
import com.htc.hospitalmanagement.dto.AppointmentDTO;
import com.htc.hospitalmanagement.Exception.AppointmentNotFoundException;
import com.htc.hospitalmanagement.Exception.DoctorNotFoundException;
import com.htc.hospitalmanagement.Exception.PatientNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
    
    @Autowired
    private AppointmentService appointmentService;
    
    @PostMapping("/book")
    public ResponseEntity<AppointmentDTO> bookAppointment(@Valid @RequestBody AppointmentDTO request) throws DoctorNotFoundException, PatientNotFoundException {
        AppointmentDTO response = appointmentService.bookAppointment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PutMapping("/{appointmentId}")
    public ResponseEntity<AppointmentDTO> updateAppointment(@PathVariable Long appointmentId, @Valid @RequestBody AppointmentDTO request) throws AppointmentNotFoundException {
        AppointmentDTO response = appointmentService.updateAppointment(appointmentId, request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{appointmentId}")
    public ResponseEntity<AppointmentDTO> getAppointmentById(@PathVariable Long appointmentId) throws AppointmentNotFoundException {
        AppointmentDTO response = appointmentService.getAppointmentById(appointmentId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentsByDoctor(@PathVariable Long doctorId) {
        List<AppointmentDTO> response = appointmentService.getAppointmentsByDoctor(doctorId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<AppointmentDTO>> getAppointmentsByPatient(@PathVariable Long patientId) {
        List<AppointmentDTO> response = appointmentService.getAppointmentsByPatient(patientId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        List<AppointmentDTO> response = appointmentService.getAllAppointments();
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{appointmentId}/cancel")
    public ResponseEntity<String> cancelAppointment(@PathVariable Long appointmentId) throws AppointmentNotFoundException {
        appointmentService.cancelAppointment(appointmentId);
        return ResponseEntity.ok("Appointment cancelled successfully");
    }
    
    @PutMapping("/{appointmentId}/complete")
    public ResponseEntity<String> completeAppointment(
            @PathVariable Long appointmentId,
            @RequestParam String diagnosis,
            @RequestParam String prescription) throws AppointmentNotFoundException {
        appointmentService.completeAppointment(appointmentId, diagnosis, prescription);
        return ResponseEntity.ok("Appointment completed successfully");
    }
}
