package com.revenda.veiculos.domain.port.out;

import com.revenda.veiculos.domain.model.Venda;
import java.util.List;

public interface VendaRepositoryPort {
    Venda salvar(Venda venda);
    List<Venda> buscarTodas();
}
