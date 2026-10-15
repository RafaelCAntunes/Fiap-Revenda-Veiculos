package com.revenda.veiculos.domain.port.out;

import com.revenda.veiculos.domain.model.Usuario;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Optional<Usuario> buscarPorUsuario(String usuario);
}
