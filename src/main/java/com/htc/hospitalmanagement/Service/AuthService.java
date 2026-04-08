package com.htc.hospitalmanagement.Service;

import com.htc.hospitalmanagement.dto.RegisterRequestDTO;
import com.htc.hospitalmanagement.dto.LoginRequestDTO;
import com.htc.hospitalmanagement.dto.AuthResponseDTO;
import com.htc.hospitalmanagement.Exception.UserNotFoundException;

public interface AuthService {
    AuthResponseDTO register(RegisterRequestDTO request) throws Exception;
    AuthResponseDTO login(LoginRequestDTO request) throws UserNotFoundException;
}
