package com.htc.hospitalmanagement.ServiceImpl;

import com.htc.hospitalmanagement.Service.AuthService;
import com.htc.hospitalmanagement.dto.RegisterRequestDTO;
import com.htc.hospitalmanagement.dto.LoginRequestDTO;
import com.htc.hospitalmanagement.dto.AuthResponseDTO;
import com.htc.hospitalmanagement.Exception.UserNotFoundException;
import com.htc.hospitalmanagement.model.User;
import com.htc.hospitalmanagement.model.UserRole;
import com.htc.hospitalmanagement.repository.UserRepository;
import com.htc.hospitalmanagement.config.JwtTokenProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {
    
    private static final Logger logger = LoggerFactory.getLogger(AuthServiceImpl.class);
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    
    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) throws Exception {
        // Check if user already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            logger.warn("Registration failed: Email already exists - {}", request.getEmail());
            throw new IllegalArgumentException("Email already registered");
        }
        
        if (userRepository.findByPhoneNumber(request.getPhoneNumber()).isPresent()) {
            logger.warn("Registration failed: Phone number already exists - {}", request.getPhoneNumber());
            throw new IllegalArgumentException("Phone number already registered");
        }
        
        // Create new user
        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phoneNumber(request.getPhoneNumber())
                .role(UserRole.valueOf(request.getRole().toUpperCase()))
                .status("ACTIVE")
                .build();
        
        User savedUser = userRepository.save(user);
        logger.info("User registered successfully: {} with role: {}", savedUser.getEmail(), savedUser.getRole());
        
        // Generate JWT token
        String token = jwtTokenProvider.generateToken(savedUser.getUserId(), savedUser.getEmail(), savedUser.getRole().toString());
        
        return AuthResponseDTO.builder()
                .token(token)
                .type("Bearer")
                .userId(savedUser.getUserId())
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .lastName(savedUser.getLastName())
                .role(savedUser.getRole().toString())
                .build();
    }
    
    @Override
    public AuthResponseDTO login(LoginRequestDTO request) throws UserNotFoundException {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + request.getEmail()));
        
        // Verify password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            logger.warn("Login failed: Invalid password for user - {}", request.getEmail());
            throw new UserNotFoundException("Invalid email or password");
        }
        
        logger.info("User logged in successfully: {}", user.getEmail());
        
        // Generate JWT token
        String token = jwtTokenProvider.generateToken(user.getUserId(), user.getEmail(), user.getRole().toString());
        
        return AuthResponseDTO.builder()
                .token(token)
                .type("Bearer")
                .userId(user.getUserId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .role(user.getRole().toString())
                .build();
    }
}
