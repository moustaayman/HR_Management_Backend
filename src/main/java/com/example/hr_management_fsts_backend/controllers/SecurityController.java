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
    private UserServiceImpl userService;
    private PasswordEncoder passwordEncoder;
    @GetMapping("/profile")
    public Authentication authentication(Authentication authentication){
        return authentication;
    }
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody UserLoginRequest userLoginRequest){
        Authentication authentication;
        try{
            authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userLoginRequest.email(), userLoginRequest.password()));
        }catch (AuthenticationException e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));

        }
        if(!authentication.isAuthenticated())
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Invalid credentials"));;

        Employe user = userService.getEmployeByEmail(userLoginRequest.email());

        Instant instant = Instant.now();
        String scope = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.joining(" "));
        JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                .issuedAt(instant)
                .expiresAt(instant.plus(10, ChronoUnit.MINUTES))
                .subject(userLoginRequest.email())
                .claim("doti", user.getDoti())
                .claim("scope", scope)
                .build();

        JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS512).build(),
                jwtClaimsSet
        );
        String jwt = jwtEncoder.encode(jwtEncoderParameters).getTokenValue();

        return ResponseEntity.ok(Map.of("accessToken", jwt));
    }

    @PostMapping("/signupProfesseur")
    public ResponseEntity<Map<String, String>> signup(@RequestBody Professeur professeurRegisterRequest){

        if(!professeurRegisterRequest.getRole().equals(Role.Professeur))
            return null;

        professeurRegisterRequest.setPassword(passwordEncoder.encode(professeurRegisterRequest.getPassword()));
        Employe user = userService.addEmploye(professeurRegisterRequest);
        Employe user1 = userService.getEmployeByEmail(professeurRegisterRequest.getEmail());


        if(!(user == null)) {
            Instant instant = Instant.now();

            JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                    .issuedAt(instant)
                    .expiresAt(instant.plus(10, ChronoUnit.MINUTES))
                    .subject(user1.getEmail())
                    .claim("doti", user.getDoti())
                    .claim("scope", user1.getRole())
                    .build();

            JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(
                    JwsHeader.with(MacAlgorithm.HS512).build(),
                    jwtClaimsSet
            );
            String jwt = jwtEncoder.encode(jwtEncoderParameters).getTokenValue();
            return ResponseEntity.ok(Map.of("jwt", jwt));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
    }
    @PostMapping("/signupRH")
    public ResponseEntity<Map<String, String>> signupRH(@RequestBody Employe employe){

        if(!employe.getRole().equals(Role.RH))
            return null;

        employe.setPassword(passwordEncoder.encode(employe.getPassword()));
        Employe user = userService.addEmploye(employe);
        Employe user1 = userService.getEmployeByEmail(employe.getEmail());

        if(!(user == null)) {
            Instant instant = Instant.now();

            JwtClaimsSet jwtClaimsSet = JwtClaimsSet.builder()
                    .issuedAt(instant)
                    .expiresAt(instant.plus(10, ChronoUnit.MINUTES))
                    .subject(user1.getEmail())
                    .claim("doti", user.getDoti())
                    .claim("scope", user1.getRole())
                    .build();

            JwtEncoderParameters jwtEncoderParameters = JwtEncoderParameters.from(
                    JwsHeader.with(MacAlgorithm.HS512).build(),
                    jwtClaimsSet
            );
            String jwt = jwtEncoder.encode(jwtEncoderParameters).getTokenValue();
            return ResponseEntity.ok(Map.of("jwt", jwt));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
    }
}