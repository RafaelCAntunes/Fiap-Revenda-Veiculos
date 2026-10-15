package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.Usuario;
import com.revenda.veiculos.domain.port.out.UsuarioRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final SpringDataUsuarioRepository repository;

    public UsuarioRepositoryAdapter(SpringDataUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Usuario> buscarPorUsuario(String usuario) {
        return repository.findByUsuario(usuario)
                .map(e -> new Usuario(e.getId(), e.getUsuario(), e.getSenha(), e    .getPapel()));
    }
}
