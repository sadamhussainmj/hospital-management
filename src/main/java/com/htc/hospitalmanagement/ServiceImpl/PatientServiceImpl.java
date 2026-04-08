package com.htc.hospitalmanagement.ServiceImpl;

import com.htc.hospitalmanagement.Service.PatientService;
import com.htc.hospitalmanagement.dto.PatientDTO;
import com.htc.hospitalmanagement.Exception.PatientNotFoundException;
import com.htc.hospitalmanagement.model.Patient;
import com.htc.hospitalmanagement.model.User;
import com.htc.hospitalmanagement.repository.PatientRepository;
import com.htc.hospitalmanagement.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {
    
    private static final Logger logger = LoggerFactory.getLogger(PatientServiceImpl.class);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    @Autowired
    private PatientRepository patientRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public PatientDTO createPatient(PatientDTO request, Long userId) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    logger.warn("Patient creation failed: User not found with ID: {}", userId);
                    return new Exception("User not found");
                });
        
        Patient patient = Patient.builder()
                .user(user)
                .dateOfBirth(LocalDate.parse(request.getDateOfBirth(), DATE_FORMATTER))
                .gender(request.getGender())
                .medicalHistory(request.getMedicalHistory())
                .bloodType(request.getBloodType())
                .allergies(request.getAllergies())
                .emergencyContactName(request.getEmergencyContactName())
                .emergencyContactPhone(request.getEmergencyContactPhone())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .zipCode(request.getZipCode())
                .build();
        
        Patient savedPatient = patientRepository.save(patient);
        logger.info("Patient created successfully with ID: {}", savedPatient.getPatientId());
        return convertToDTO(savedPatient);
    }
    
    @Override
    public PatientDTO updatePatient(Long patientId, PatientDTO request) throws PatientNotFoundException {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));
        
        if (request.getDateOfBirth() != null) patient.setDateOfBirth(LocalDate.parse(request.getDateOfBirth(), DATE_FORMATTER));
        if (request.getGender() != null) patient.setGender(request.getGender());
        if (request.getMedicalHistory() != null) patient.setMedicalHistory(request.getMedicalHistory());
        if (request.getBloodType() != null) patient.setBloodType(request.getBloodType());
        if (request.getAllergies() != null) patient.setAllergies(request.getAllergies());
        if (request.getEmergencyContactName() != null) patient.setEmergencyContactName(request.getEmergencyContactName());
        if (request.getEmergencyContactPhone() != null) patient.setEmergencyContactPhone(request.getEmergencyContactPhone());
        if (request.getAddress() != null) patient.setAddress(request.getAddress());
        if (request.getCity() != null) patient.setCity(request.getCity());
        if (request.getState() != null) patient.setState(request.getState());
        if (request.getZipCode() != null) patient.setZipCode(request.getZipCode());
        
        Patient updatedPatient = patientRepository.save(patient);
        logger.info("Patient updated successfully with ID: {}", patientId);
        return convertToDTO(updatedPatient);
    }
    
    @Override
    public PatientDTO getPatientById(Long patientId) throws PatientNotFoundException {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + patientId));
        return convertToDTO(patient);
    }
    
    @Override
    public PatientDTO getPatientByUserId(Long userId) throws PatientNotFoundException {
        Patient patient = patientRepository.findByUserUserId(userId)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found for user ID: " + userId));
        return convertToDTO(patient);
    }
    
    @Override
    public List<PatientDTO> getAllPatients() {
        return patientRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public void deletePatient(Long patientId) throws PatientNotFoundException {
        if (!patientRepository.existsById(patientId)) {
            throw new PatientNotFoundException("Patient not found with ID: " + patientId);
        }
        patientRepository.deleteById(patientId);
        logger.info("Patient deleted successfully with ID: {}", patientId);
    }
    
    private PatientDTO convertToDTO(Patient patient) {
        return PatientDTO.builder()
                .patientId(patient.getPatientId())
                .email(patient.getUser().getEmail())
                .firstName(patient.getUser().getFirstName())
                .lastName(patient.getUser().getLastName())
                .phoneNumber(patient.getUser().getPhoneNumber())
                .dateOfBirth(patient.getDateOfBirth().format(DATE_FORMATTER))
                .gender(patient.getGender())
                .medicalHistory(patient.getMedicalHistory())
                .bloodType(patient.getBloodType())
                .allergies(patient.getAllergies())
                .emergencyContactName(patient.getEmergencyContactName())
                .emergencyContactPhone(patient.getEmergencyContactPhone())
                .address(patient.getAddress())
                .city(patient.getCity())
                .state(patient.getState())
                .zipCode(patient.getZipCode())
                .createdAt(patient.getCreatedAt().toString())
                .updatedAt(patient.getUpdatedAt().toString())
                .build();
    }
}
