package com.htc.hospitalmanagement.ServiceImpl;

import com.htc.hospitalmanagement.Service.DoctorService;
import com.htc.hospitalmanagement.dto.DoctorDTO;
import com.htc.hospitalmanagement.Exception.DoctorNotFoundException;
import com.htc.hospitalmanagement.model.Doctor;
import com.htc.hospitalmanagement.model.User;
import com.htc.hospitalmanagement.repository.DoctorRepository;
import com.htc.hospitalmanagement.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {
    
    private static final Logger logger = LoggerFactory.getLogger(DoctorServiceImpl.class);
    
    @Autowired
    private DoctorRepository doctorRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Override
    public DoctorDTO createDoctor(DoctorDTO request, Long userId) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));
        
        Doctor doctor = Doctor.builder()
                .user(user)
                .specialization(request.getSpecialization())
                .licenseNumber(request.getLicenseNumber())
                .yearsOfExperience(Integer.parseInt(request.getExperience()))
                .bio(request.getBio())
                .isAvailable(true)
                .officeAddress(request.getOfficeAddress())
                .consultationFee(request.getConsultationFee())
                .build();
        
        Doctor savedDoctor = doctorRepository.save(doctor);
        logger.info("Doctor created successfully with ID: {}", savedDoctor.getDoctorId());
        return convertToDTO(savedDoctor);
    }
    
    @Override
    public DoctorDTO updateDoctor(Long doctorId, DoctorDTO request) throws DoctorNotFoundException {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + doctorId));
        
        if (request.getSpecialization() != null) doctor.setSpecialization(request.getSpecialization());
        if (request.getBio() != null) doctor.setBio(request.getBio());
        if (request.getIsAvailable() != null) doctor.setIsAvailable(request.getIsAvailable());
        if (request.getOfficeAddress() != null) doctor.setOfficeAddress(request.getOfficeAddress());
        if (request.getConsultationFee() != null) doctor.setConsultationFee(request.getConsultationFee());
        
        Doctor updatedDoctor = doctorRepository.save(doctor);
        return convertToDTO(updatedDoctor);
    }
    
    @Override
    public DoctorDTO getDoctorById(Long doctorId) throws DoctorNotFoundException {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + doctorId));
        return convertToDTO(doctor);
    }
    
    @Override
    public DoctorDTO getDoctorByUserId(Long userId) throws DoctorNotFoundException {
        Doctor doctor = doctorRepository.findByUserUserId(userId)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found for user ID: " + userId));
        return convertToDTO(doctor);
    }
    
    @Override
    public List<DoctorDTO> getAllDoctors() {
        return doctorRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public List<DoctorDTO> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization)
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public List<DoctorDTO> getAvailableDoctors() {
        return doctorRepository.findByIsAvailableTrue()
                .stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    
    @Override
    public void deleteDoctor(Long doctorId) throws DoctorNotFoundException {
        if (!doctorRepository.existsById(doctorId)) {
            throw new DoctorNotFoundException("Doctor not found with ID: " + doctorId);
        }
        doctorRepository.deleteById(doctorId);
    }
    
    private DoctorDTO convertToDTO(Doctor doctor) {
        return DoctorDTO.builder()
                .doctorId(doctor.getDoctorId())
                .email(doctor.getUser().getEmail())
                .firstName(doctor.getUser().getFirstName())
                .lastName(doctor.getUser().getLastName())
                .phoneNumber(doctor.getUser().getPhoneNumber())
                .specialization(doctor.getSpecialization())
                .licenseNumber(doctor.getLicenseNumber())
                .experience(doctor.getYearsOfExperience().toString())
                .bio(doctor.getBio())
                .isAvailable(doctor.getIsAvailable())
                .officeAddress(doctor.getOfficeAddress())
                .consultationFee(doctor.getConsultationFee())
                .createdAt(doctor.getCreatedAt().toString())
                .updatedAt(doctor.getUpdatedAt().toString())
                .build();
    }
}
