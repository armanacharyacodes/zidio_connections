package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.AuthResponseDTO;
import com.zidio_connections.zidio_connections.dto.LoginRequestDTO;
import com.zidio_connections.zidio_connections.dto.UserDTO;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.security.JwtUtil;
import com.zidio_connections.zidio_connections.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody UserDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );
        String token = jwtUtil.generateToken(auth);
        return ResponseEntity.ok(new AuthResponseDTO(token, "Login successful"));
    }

    @PostMapping("/logout-simple")
    public ResponseEntity<String> logoutSimple() {
        authService.logoutSimple();
        return ResponseEntity.ok("Logged out successfully");
    }

//    @PostMapping("/logout")
//    public ResponseEntity<String> logout(HttpServletRequest request) {
//        String header = request.getHeader("Authorization");
//        if (header != null && header.startsWith("Bearer ")) {
//            authService.logout(header);
//        }
//        return ResponseEntity.ok("Logged out successfully");
//    }

    @GetMapping("/authCheck")
    public String authCheck() {
        return "Authorization Controller";
    }
}