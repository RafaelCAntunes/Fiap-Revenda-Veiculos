package com.revenda.veiculos.domain.port.out;

import com.revenda.veiculos.domain.model.HistoricoAlteracao;
import java.util.List;

public interface HistoricoRepositoryPort {
    HistoricoAlteracao registrar(HistoricoAlteracao historico);
    List<HistoricoAlteracao> buscarPorVeiculo(Long veiculoId);
}
