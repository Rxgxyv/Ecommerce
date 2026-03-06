package IdentityService.service;

//
//import IdentityService.repo.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.security.crypto.password.PasswordEncoder;

import IdentityService.Entities.AccountStatus;
import IdentityService.Entities.Role;
import IdentityService.repo.UserRepository;
import IdentityService.DTO.RegisterRequest;
import IdentityService.DTO.LoginRequest;
import IdentityService.DTO.AuthResponse;
import IdentityService.Entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService  jwtService;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email Already Exist");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.CUSTOMER);
        user.setStatus(AccountStatus.ACTIVE);
        user.setCreatedAt(Instant.now());

        User savedUser = userRepository.save(user);

        String token = jwtService.generateToken(savedUser.getID().toString(), savedUser.getRole().name());
        // TEMP implementation just to remove error
        return new AuthResponse(token);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("Invalid Credentials"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("Invlaid Credentials");
        }

        user.setLastLogin(Instant.now());
        userRepository.save(user);

        String token = jwtService.generateToken(user.getID().toString(), user.getRole().name());
        return new AuthResponse(token);
    }

}
