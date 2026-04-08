package com.htc.hospitalmanagement.repository;

import com.htc.hospitalmanagement.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByLicenseNumber(String licenseNumber);
    List<Doctor> findBySpecialization(String specialization);
    List<Doctor> findByIsAvailableTrue();
    @Query("SELECT d FROM Doctor d WHERE d.specialization = :specialization AND d.isAvailable = true")
    List<Doctor> findAvailableDoctorsBySpecialization(String specialization);
    Optional<Doctor> findByUserUserId(Long userId);
}
