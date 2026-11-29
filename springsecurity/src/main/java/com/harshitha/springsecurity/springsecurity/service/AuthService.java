package com.harshitha.springsecurity.springsecurity.service;

import com.harshitha.springsecurity.springsecurity.dto.LoginDTO;
import com.harshitha.springsecurity.springsecurity.dto.LoginResponseDto;
import com.harshitha.springsecurity.springsecurity.entities.User;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginResponseDto login(LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getEmail(), loginDTO.getPassword())
        );

        User user = (User) authentication.getPrincipal();
        return new LoginResponseDto(user.getId(), jwtService.generateAccessToken(user), jwtService.generateRefreshToken(user));
    }
}
