package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Veiculo;
import java.util.List;

public interface ListarVitrineUseCase {
    List<Veiculo> executar();
}
