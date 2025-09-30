package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.AuthResponseDTO;
import com.zidio_connections.zidio_connections.dto.LoginRequestDTO;
import com.zidio_connections.zidio_connections.dto.UserDTO;
import com.zidio_connections.zidio_connections.entity.User;
import com.zidio_connections.zidio_connections.enums.Role;
import com.zidio_connections.zidio_connections.security.JwtUtil;
import com.zidio_connections.zidio_connections.security.UserPrincipal;
import com.zidio_connections.zidio_connections.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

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

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestBody String token) {
        if (token == null || token.isBlank()) {
            return ResponseEntity.badRequest().body("Token is required");
        }
        authService.logout(token);
        return ResponseEntity.ok("Logout successful");
    }

    @PostMapping("/loginAdmin")
    public ResponseEntity<AuthResponseDTO> loginAdmin(@RequestBody LoginRequestDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );
        UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
        User user = principal.user();
        if (user.getRole() != Role.ROLE_ADMIN) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new AuthResponseDTO(null, "Not an admin"));
        }
        String token = jwtUtil.generateToken(auth);
        return ResponseEntity.ok(new AuthResponseDTO(token, "Admin login successful"));
    }

    @PostMapping("/loginJobSeeker")
    public ResponseEntity<AuthResponseDTO> loginJobSeeker(@RequestBody LoginRequestDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );
        UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
        User user = principal.user();
        if (user.getRole() != Role.ROLE_APPLIER) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new AuthResponseDTO(null, "Not a job-seeker"));
        }
        String token = jwtUtil.generateToken(auth);
        return ResponseEntity.ok(new AuthResponseDTO(token, "Job-seeker login successful"));
    }

    @PostMapping("/loginRecruiter")
    public ResponseEntity<AuthResponseDTO> loginRecruiter(@RequestBody LoginRequestDTO dto) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );
        UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
        User user = principal.user();
        if (user.getRole() != Role.ROLE_RECRUITER) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(new AuthResponseDTO(null, "Not a recruiter"));
        }
        String token = jwtUtil.generateToken(auth);
        return ResponseEntity.ok(new AuthResponseDTO(token, "Recruiter login successful"));
    }

    @GetMapping("/byUsername/{userName}")
    public ResponseEntity<?> getUserByUserName(@PathVariable String userName) {
        try {
            User user = authService.getUserByUserName(userName);
            return ResponseEntity.ok(user);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
        }
    }
}
