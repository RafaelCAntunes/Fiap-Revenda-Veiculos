package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.HistoricoAlteracao;
import com.revenda.veiculos.domain.port.out.HistoricoRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class HistoricoRepositoryAdapter implements HistoricoRepositoryPort {

    private final SpringDataHistoricoRepository repository;

    public HistoricoRepositoryAdapter(SpringDataHistoricoRepository repository) {
        this.repository = repository;
    }

    @Override
    public HistoricoAlteracao registrar(HistoricoAlteracao historico) {
        HistoricoAlteracaoEntity e = new HistoricoAlteracaoEntity();
        e.setVeiculoId(historico.getVeiculoId());
        e.setTipoAlteracao(historico.getTipoAlteracao());
        e.setDescricao(historico.getDescricao());
        e.setDataHora(historico.getDataHora());

        HistoricoAlteracaoEntity salvo = repository.save(e);
        return new HistoricoAlteracao(salvo.getId(), salvo.getVeiculoId(), salvo.getTipoAlteracao(), salvo.getDescricao(), salvo.getDataHora());
    }

    @Override
    public List<HistoricoAlteracao> buscarPorVeiculo(Long veiculoId) {
        return repository.findByVeiculoIdOrderByDataHoraDesc(veiculoId).stream()
                .map(e -> new HistoricoAlteracao(e.getId(), e.getVeiculoId(), e.getTipoAlteracao(), e.getDescricao(), e.getDataHora()))
                .collect(Collectors.toList());
    }
}
