package com.veterinaria.unidosPorLosAnimales.controller;

import com.veterinaria.unidosPorLosAnimales.dto.AuthResponse;
import com.veterinaria.unidosPorLosAnimales.dto.LoginRequest;
import com.veterinaria.unidosPorLosAnimales.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) {
        // 1. Intentamos autenticar al usuario con sus credenciales
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // 2. Si es exitoso, lo guardamos en el contexto de seguridad
        SecurityContextHolder.getContext().setAuthentication(authentication);

        // 3. Generamos token
        String jwt = jwtUtil.generateToken(loginRequest.getUsername());

        // 4. Se lo enviamos de vuelta al cliente
        return ResponseEntity.ok(new AuthResponse(jwt));
    }
}