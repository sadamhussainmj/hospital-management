package com.htc.hospitalmanagement.Controller;

import com.htc.hospitalmanagement.Service.DoctorService;
import com.htc.hospitalmanagement.dto.DoctorDTO;
import com.htc.hospitalmanagement.Exception.DoctorNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    
    @Autowired
    private DoctorService doctorService;
    
    @PostMapping("/create/{userId}")
    public ResponseEntity<DoctorDTO> createDoctor(@PathVariable Long userId, @Valid @RequestBody DoctorDTO request) throws Exception {
        DoctorDTO response = doctorService.createDoctor(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PutMapping("/{doctorId}")
    public ResponseEntity<DoctorDTO> updateDoctor(@PathVariable Long doctorId, @Valid @RequestBody DoctorDTO request) throws DoctorNotFoundException {
        DoctorDTO response = doctorService.updateDoctor(doctorId, request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{doctorId}")
    public ResponseEntity<DoctorDTO> getDoctorById(@PathVariable Long doctorId) throws DoctorNotFoundException {
        DoctorDTO response = doctorService.getDoctorById(doctorId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<DoctorDTO> getDoctorByUserId(@PathVariable Long userId) throws DoctorNotFoundException {
        DoctorDTO response = doctorService.getDoctorByUserId(userId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<DoctorDTO>> getAllDoctors() {
        List<DoctorDTO> response = doctorService.getAllDoctors();
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<DoctorDTO>> getDoctorsBySpecialization(@PathVariable String specialization) {
        List<DoctorDTO> response = doctorService.getDoctorsBySpecialization(specialization);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/available/all")
    public ResponseEntity<List<DoctorDTO>> getAvailableDoctors() {
        List<DoctorDTO> response = doctorService.getAvailableDoctors();
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{doctorId}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long doctorId) throws DoctorNotFoundException {
        doctorService.deleteDoctor(doctorId);
        return ResponseEntity.ok("Doctor deleted successfully");
    }
}
