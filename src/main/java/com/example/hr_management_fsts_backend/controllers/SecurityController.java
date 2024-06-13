package com.example.hr_management_fsts_backend.controllers;

import com.example.hr_management_fsts_backend.DTOs.UserLoginRequest;
import com.example.hr_management_fsts_backend.entities.Employe;
import com.example.hr_management_fsts_backend.entities.Professeur;
import com.example.hr_management_fsts_backend.enums.Role;
import com.example.hr_management_fsts_backend.services.ServiceImpl.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/auth")
public class SecurityController {

    private AuthenticationManager authenticationManager;
    private JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;
    private UserServiceImpl userService;
    private PasswordEncoder passwordEncoder;

    @GetMapping("/profile")
    public Authentication authentication(Authentication authentication) {
        return authentication;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserLoginRequest userLoginRequest) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(userLoginRequest.email(), userLoginRequest.password()));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));
        }
        if (!authentication.isAuthenticated())
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));

        Employe user = userService.getEmployeByEmail(userLoginRequest.email());

        Instant instant = Instant.now();
        String scope = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(" "));

        String accessToken = generateToken(userLoginRequest.email(), user.getDoti().toString(), scope, instant, 10); // 10 minutes validity
        String refreshToken = generateRefreshToken(userLoginRequest.email(), 30); // 30 days validity

        userService.saveRefreshToken(user.getEmail(), refreshToken);

        return ResponseEntity.ok(Map.of("accessToken", accessToken, "refreshToken", refreshToken));
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<Map<String, String>> refreshToken(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");

        try {
            Jwt decodedJwt = jwtDecoder.decode(refreshToken);
            String email = decodedJwt.getSubject();
            Employe user = userService.getEmployeByEmail(email);

            Instant now = Instant.now();
            String scope = user.getRole().toString();
            String accessToken = generateToken(email, user.getDoti().toString(), scope, now, 10); // 10 minutes validity

            return ResponseEntity.ok(Map.of("accessToken", accessToken));
        } catch (JwtException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid refresh token"));
        }
    }

    @PostMapping("/signupProfesseur")
    public ResponseEntity<Map<String, String>> signupProfesseur(@RequestBody Professeur professeurRegisterRequest) {
        if (!professeurRegisterRequest.getRole().equals(Role.Professeur))
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid role"));

        professeurRegisterRequest.setPassword(passwordEncoder.encode(professeurRegisterRequest.getPassword()));
        Employe user = userService.addEmploye(professeurRegisterRequest);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", "User could not be created"));
        }

        Employe user1 = userService.getEmployeByEmail(professeurRegisterRequest.getEmail());

        Instant instant = Instant.now();
        String scope = user1.getRole().toString();

        String accessToken = generateToken(user1.getEmail(), user1.getDoti().toString(), scope, instant, 10); // 10 minutes validity
        String refreshToken = generateRefreshToken(user1.getEmail(), 30); // 30 days validity

        userService.saveRefreshToken(user1.getEmail(), refreshToken);

        return ResponseEntity.ok(Map.of("accessToken", accessToken, "refreshToken", refreshToken));
    }

    @PostMapping("/signupRH")
    public ResponseEntity<Map<String, String>> signupRH(@RequestBody Employe employe) {
        if (!employe.getRole().equals(Role.RH))
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid role"));

        employe.setPassword(passwordEncoder.encode(employe.getPassword()));
        Employe user = userService.addEmploye(employe);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", "User could not be created"));
        }

        Employe user1 = userService.getEmployeByEmail(employe.getEmail());

        Instant instant = Instant.now();
        String scope = user1.getRole().toString();

        String accessToken = generateToken(user1.getEmail(), user1.getDoti().toString(), scope, instant, 10); // 10 minutes validity
        String refreshToken = generateRefreshToken(user1.getEmail(), 30); // 30 days validity

        userService.saveRefreshToken(user1.getEmail(), refreshToken);

        return ResponseEntity.ok(Map.of("accessToken", accessToken, "refreshToken", refreshToken));
    }

    private String generateToken(String email, String doti, String scope, Instant now, int validityMinutes) {
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .issuedAt(now)
                .expiresAt(now.plus(validityMinutes, ChronoUnit.MINUTES))
                .subject(email)
                .claim("doti", doti)
                .claim("scope", scope)
                .build();

        JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS512).build(),
                jwtClaimsSet
        );
        return jwtEncoder.encode(jwtEncoderParameters).getTokenValue();
    }

    private String generateRefreshToken(String email, int validityDays) {
        Instant now = Instant.now();
        Instant expiry = now.plus(validityDays, ChronoUnit.DAYS);

        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .subject(email)
                .issuedAt(now)
                .expiresAt(expiry)
                .build();

        JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS512).build(),
                jwtClaimsSet
        );
        return jwtEncoder.encode(jwtEncoderParameters).getTokenValue();
    }
}
