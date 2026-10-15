package com.revenda.veiculos.domain.port.in;

public interface AutenticarUsuarioUseCase {
    String executar(String usuario, String senha);
}
