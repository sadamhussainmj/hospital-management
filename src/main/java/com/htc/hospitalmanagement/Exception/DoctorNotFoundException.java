package com.htc.hospitalmanagement.Exception;

public class DoctorNotFoundException extends Exception {
    
    public DoctorNotFoundException(String message) {
        super(message);
    }
    
    public DoctorNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
