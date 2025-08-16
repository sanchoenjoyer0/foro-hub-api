package com.forohub.api.controller;

import com.forohub.api.domain.dto.AuthResponse;
import com.forohub.api.domain.dto.LoginRequest;
import com.forohub.api.domain.dto.RegistroUsuarioRequest;
import com.forohub.api.domain.service.TokenService;
import com.forohub.api.domain.usuario.Usuario;
import com.forohub.api.domain.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest request){
        var authToken = new UsernamePasswordAuthenticationToken(request.correoElectronico(), request.contrasena());
        authenticationManager.authenticate(authToken);
        String token = tokenService.generarToken(request.correoElectronico());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/usuarios")
    public ResponseEntity<?> registro(@RequestBody @Valid RegistroUsuarioRequest request){
        if(usuarioRepository.findByCorreoElectronico(request.correoElectronico()).isPresent()){
            return ResponseEntity.badRequest().body("Correo ya registrado");
        }
        Usuario u = new Usuario();
        u.setNombre(request.nombre());
        u.setCorreoElectronico(request.correoElectronico());
        u.setContrasena(passwordEncoder.encode(request.contrasena()));
        usuarioRepository.save(u);
        return ResponseEntity.ok().build();
    }

}
