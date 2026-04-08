package com.htc.hospitalmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDTO {
    
    private Long appointmentId;
    
    @NotNull(message = "Doctor ID is required")
    private Long doctorId;
    
    @NotNull(message = "Patient ID is required")
    private Long patientId;
    
    @NotNull(message = "Appointment date is required")
    private LocalDateTime appointmentDate;
    
    @NotBlank(message = "Status is required")
    private String status;
    
    private String reason;
    private String notes;
    private String prescription;
    private String diagnosis;
    
    private String doctorName;
    private String doctorSpecialization;
    private String patientName;
    private String createdAt;
    private String updatedAt;
}
