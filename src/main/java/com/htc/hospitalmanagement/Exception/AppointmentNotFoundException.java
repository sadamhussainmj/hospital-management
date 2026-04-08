package com.htc.hospitalmanagement.Exception;

public class AppointmentNotFoundException extends Exception {
    
    public AppointmentNotFoundException(String message) {
        super(message);
    }
    
    public AppointmentNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
