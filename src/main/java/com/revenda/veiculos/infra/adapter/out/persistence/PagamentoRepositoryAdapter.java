package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.Pagamento;
import com.revenda.veiculos.domain.model.StatusPagamento;
import com.revenda.veiculos.domain.port.out.PagamentoRepositoryPort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PagamentoRepositoryAdapter implements PagamentoRepositoryPort {

    private final SpringDataPagamentoRepository repository;

    public PagamentoRepositoryAdapter(SpringDataPagamentoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Pagamento salvar(Pagamento p) {
        PagamentoEntity e = new PagamentoEntity();
        e.setId(p.getId());
        e.setCodigoPagamento(p.getCodigoPagamento());
        e.setIntencaoCompraId(p.getIntencaoCompraId());
        e.setVeiculoId(p.getVeiculoId());
        e.setCpfCliente(p.getCpfCliente());
        e.setNomeCliente(p.getNomeCliente());
        e.setTelefoneCliente(p.getTelefoneCliente());
        e.setValor(p.getValor());
        e.setStatus(p.getStatus());
        e.setDataCriacao(p.getDataCriacao());
        e.setDataAtualizacao(p.getDataAtualizacao());

        PagamentoEntity salvo = repository.save(e);
        return toDomain(salvo);
    }

    @Override
    public Optional<Pagamento> buscarPorCodigoPagamento(String codigoPagamento) {
        return repository.findByCodigoPagamento(codigoPagamento).map(this::toDomain);
    }

    @Override
    public List<Pagamento> buscarPendentesExpiradosAntesDe(LocalDateTime limite) {
        return repository.findByStatusAndDataCriacaoBefore(StatusPagamento.AGUARDANDO_PAGAMENTO, limite).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private Pagamento toDomain(PagamentoEntity e) {
        return new Pagamento(
                e.getId(),
                e.getCodigoPagamento(),
                e.getIntencaoCompraId(),
                e.getVeiculoId(),
                e.getCpfCliente(),
                e.getNomeCliente(),
                e.getTelefoneCliente(),
                e.getValor(),
                e.getStatus(),
                e.getDataCriacao(),
                e.getDataAtualizacao()
        );
    }
}
