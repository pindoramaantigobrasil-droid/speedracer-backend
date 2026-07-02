package com.speedracer_backend.controller;

import com.speedracer_backend.dto.LoginRequestDTO;
import com.speedracer_backend.dto.LoginResponseDTO;
import com.speedracer_backend.dto.RegisterRequestDTO;
import com.speedracer_backend.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(
        name = "Autenticação",
        description = "Endpoints de autenticação do sistema"
)
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Realiza login")
    public ResponseEntity<LoginResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO dto
    ) {

        LoginResponseDTO response = authService.login(dto);

        return ResponseEntity.ok(response);

    }

    @PostMapping("/register")
    @Operation(summary = "Cadastrar usuário")
    public ResponseEntity<String> registrar(
            @Valid @RequestBody RegisterRequestDTO dto
    ) {

        authService.registrar(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Usuário cadastrado com sucesso.");

    }

}