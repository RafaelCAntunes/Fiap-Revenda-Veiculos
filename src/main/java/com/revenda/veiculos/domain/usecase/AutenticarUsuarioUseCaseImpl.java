package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.Usuario;
import com.revenda.veiculos.domain.port.in.AutenticarUsuarioUseCase;
import com.revenda.veiculos.domain.port.out.UsuarioRepositoryPort;
import com.revenda.veiculos.infra.security.JwtTokenService;

public class AutenticarUsuarioUseCaseImpl implements AutenticarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepository;
    private final JwtTokenService jwtTokenService;

    public AutenticarUsuarioUseCaseImpl(UsuarioRepositoryPort usuarioRepository, JwtTokenService jwtTokenService) {
        this.usuarioRepository = usuarioRepository;
        this.jwtTokenService = jwtTokenService;
    }

    @Override
    public String executar(String usuario, String senha) {
        Usuario user = usuarioRepository.buscarPorUsuario(usuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuário ou senha inválidos."));

        if (!user.getSenha().equals(senha)) {
            throw new IllegalArgumentException("Usuário ou senha inválidos.");
        }

        return jwtTokenService.gerarToken(user.getUsuario(), user.getPapel());
    }
}
