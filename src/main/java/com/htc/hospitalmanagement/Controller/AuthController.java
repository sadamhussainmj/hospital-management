package com.htc.hospitalmanagement.Controller;

import com.htc.hospitalmanagement.Service.AuthService;
import com.htc.hospitalmanagement.dto.RegisterRequestDTO;
import com.htc.hospitalmanagement.dto.LoginRequestDTO;
import com.htc.hospitalmanagement.dto.AuthResponseDTO;
import com.htc.hospitalmanagement.Exception.UserNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request) throws Exception {
        AuthResponseDTO response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) throws UserNotFoundException {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
