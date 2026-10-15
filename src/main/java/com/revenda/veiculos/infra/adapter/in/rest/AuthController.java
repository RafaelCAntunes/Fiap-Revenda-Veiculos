package com.revenda.veiculos.infra.adapter.in.rest;

import com.revenda.veiculos.domain.port.in.AutenticarUsuarioUseCase;
import com.revenda.veiculos.infra.adapter.in.rest.dto.LoginRequestDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AutenticarUsuarioUseCase autenticarUsuarioUseCase;

    public AuthController(AutenticarUsuarioUseCase autenticarUsuarioUseCase) {
        this.autenticarUsuarioUseCase = autenticarUsuarioUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequestDTO dto) {
        String token = autenticarUsuarioUseCase.executar(dto.usuario(), dto.senha());
        return ResponseEntity.ok(Map.of("token", token));
    }
}
