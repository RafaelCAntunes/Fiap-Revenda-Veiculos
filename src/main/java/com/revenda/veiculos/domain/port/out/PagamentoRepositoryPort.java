package com.revenda.veiculos.domain.port.out;

import com.revenda.veiculos.domain.model.Pagamento;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PagamentoRepositoryPort {
    Pagamento salvar(Pagamento pagamento);
    Optional<Pagamento> buscarPorCodigoPagamento(String codigoPagamento);
    List<Pagamento> buscarPendentesExpiradosAntesDe(LocalDateTime limite);
}
