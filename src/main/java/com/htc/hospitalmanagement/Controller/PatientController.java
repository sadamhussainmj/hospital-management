package com.htc.hospitalmanagement.Controller;

import com.htc.hospitalmanagement.Service.PatientService;
import com.htc.hospitalmanagement.dto.PatientDTO;
import com.htc.hospitalmanagement.Exception.PatientNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
    
    @Autowired
    private PatientService patientService;
    
    @PostMapping("/create/{userId}")
    public ResponseEntity<PatientDTO> createPatient(@PathVariable Long userId, @Valid @RequestBody PatientDTO request) throws Exception {
        PatientDTO response = patientService.createPatient(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PutMapping("/{patientId}")
    public ResponseEntity<PatientDTO> updatePatient(@PathVariable Long patientId, @Valid @RequestBody PatientDTO request) throws PatientNotFoundException {
        PatientDTO response = patientService.updatePatient(patientId, request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{patientId}")
    public ResponseEntity<PatientDTO> getPatientById(@PathVariable Long patientId) throws PatientNotFoundException {
        PatientDTO response = patientService.getPatientById(patientId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<PatientDTO> getPatientByUserId(@PathVariable Long userId) throws PatientNotFoundException {
        PatientDTO response = patientService.getPatientByUserId(userId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<PatientDTO>> getAllPatients() {
        List<PatientDTO> response = patientService.getAllPatients();
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{patientId}")
    public ResponseEntity<String> deletePatient(@PathVariable Long patientId) throws PatientNotFoundException {
        patientService.deletePatient(patientId);
        return ResponseEntity.ok("Patient deleted successfully");
    }
}
