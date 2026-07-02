package com.speedracer_backend.service;

import com.speedracer_backend.dto.LoginRequestDTO;
import com.speedracer_backend.dto.LoginResponseDTO;
import com.speedracer_backend.dto.RegisterRequestDTO;
import com.speedracer_backend.model.Usuario;
import com.speedracer_backend.repository.UsuarioRepository;
import com.speedracer_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    public LoginResponseDTO login(LoginRequestDTO dto) {

        Usuario usuario = usuarioRepository
                .findByEmail(dto.getEmail())
                .orElseThrow(() ->
                        new BadCredentialsException("E-mail ou senha inválidos.")
                );

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new BadCredentialsException("E-mail ou senha inválidos.");
        }

        String token = jwtService.gerarToken(
                usuario.getEmail(),
                usuario.getRole()
        );

        return LoginResponseDTO.builder()
                .token(token)
                .tipo("Bearer")
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .role(usuario.getRole())
                .build();

    }

    public void registrar(RegisterRequestDTO dto) {

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }

        Usuario usuario = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .telefone(dto.getTelefone())
                .senha(passwordEncoder.encode(dto.getSenha()))
                .role("USER")
                .build();

        usuarioRepository.save(usuario);

    }

}