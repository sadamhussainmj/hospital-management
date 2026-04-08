package com.htc.hospitalmanagement.Service;

public interface UserService {
    Object getUserById(Long userId) throws Exception;
    Object getUserByEmail(String email) throws Exception;
}
