package com.htc.hospitalmanagement.Exception;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.htc.hospitalmanagement.dto.APIErrorResponse;

@RestControllerAdvice
public class GlobalException {
    
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<APIErrorResponse> handleUserNotFoundException(
            UserNotFoundException ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(ex.getMessage())
                .status("NOT_FOUND")
                .statusCode(HttpStatus.NOT_FOUND.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(DoctorNotFoundException.class)
    public ResponseEntity<APIErrorResponse> handleDoctorNotFoundException(
            DoctorNotFoundException ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(ex.getMessage())
                .status("NOT_FOUND")
                .statusCode(HttpStatus.NOT_FOUND.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<APIErrorResponse> handlePatientNotFoundException(
            PatientNotFoundException ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(ex.getMessage())
                .status("NOT_FOUND")
                .statusCode(HttpStatus.NOT_FOUND.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(AppointmentNotFoundException.class)
    public ResponseEntity<APIErrorResponse> handleAppointmentNotFoundException(
            AppointmentNotFoundException ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(ex.getMessage())
                .status("NOT_FOUND")
                .statusCode(HttpStatus.NOT_FOUND.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }
    
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<APIErrorResponse> handleUnauthorizedException(
            UnauthorizedException ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(ex.getMessage())
                .status("UNAUTHORIZED")
                .statusCode(HttpStatus.UNAUTHORIZED.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIErrorResponse> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex, WebRequest request) {
        String message = ex.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(message)
                .status("BAD_REQUEST")
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<APIErrorResponse> handleIllegalArgumentException(
            IllegalArgumentException ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message(ex.getMessage())
                .status("BAD_REQUEST")
                .statusCode(HttpStatus.BAD_REQUEST.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIErrorResponse> handleGlobalException(
            Exception ex, WebRequest request) {
        APIErrorResponse errorResponse = APIErrorResponse.builder()
                .message("Internal Server Error: " + ex.getMessage())
                .status("INTERNAL_SERVER_ERROR")
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .timestamp(System.currentTimeMillis())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
