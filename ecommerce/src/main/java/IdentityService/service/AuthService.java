package IdentityService.service;

import IdentityService.DTO.AuthResponse;
import IdentityService.DTO.LoginRequest;
import IdentityService.DTO.RegisterRequest;

public interface AuthService {

    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);

}
