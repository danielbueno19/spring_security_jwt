package com.security_jwt.service;

import com.security_jwt.dto.JwtResponse;
import com.security_jwt.dto.LoginRequest;
import com.security_jwt.dto.RegisterRequest;
import com.security_jwt.entity.Role;
import com.security_jwt.entity.Usuario;
import com.security_jwt.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public JwtResponse login(LoginRequest loginRequest){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(), loginRequest.getPassword()
        ));

        UserDetails usuario = usuarioRepository.findByUsername(loginRequest.getUsername()).orElseThrow();

        String token = jwtService.getToken(usuario);

        return JwtResponse
                .builder()
                .token(token)
                .build();
    }

    public JwtResponse registrarUsuario(RegisterRequest registerRequest){
        Usuario usuario = Usuario.builder()
                .nombre(registerRequest.getNombre())
                .apellido(registerRequest.getApellido())
                .pais(registerRequest.getPais())
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(Role.USER)
                .build();

        usuarioRepository.save(usuario);

        return JwtResponse
                .builder()
                .token(jwtService.getToken(usuario))
                .build();
    }
}
