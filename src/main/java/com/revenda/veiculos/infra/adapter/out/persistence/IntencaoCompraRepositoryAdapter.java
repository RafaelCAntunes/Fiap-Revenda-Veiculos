package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.IntencaoCompra;
import com.revenda.veiculos.domain.port.out.IntencaoCompraRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class IntencaoCompraRepositoryAdapter implements IntencaoCompraRepositoryPort {

    private final SpringDataIntencaoRepository repository;

    public IntencaoCompraRepositoryAdapter(SpringDataIntencaoRepository repository) {
        this.repository = repository;
    }

    @Override
    public IntencaoCompra salvar(IntencaoCompra i) {
        IntencaoCompraEntity e = new IntencaoCompraEntity();
        e.setId(i.getId());
        e.setVeiculoId(i.getVeiculoId());
        e.setCpfCliente(i.getCpfCliente());
        e.setNomeCliente(i.getNomeCliente());
        e.setTelefoneCliente(i.getTelefoneCliente());
        e.setDataIntencao(i.getDataIntencao());
        e.setStatus(i.getStatus());

        IntencaoCompraEntity salvo = repository.save(e);
        return new IntencaoCompra(salvo.getId(), salvo.getVeiculoId(), salvo.getCpfCliente(), salvo.getNomeCliente(), salvo.getTelefoneCliente(), salvo.getDataIntencao(), salvo.getStatus());
    }

    @Override
    public Optional<IntencaoCompra> buscarPorId(Long id) {
        return repository.findById(id)
                .map(e -> new IntencaoCompra(e.getId(), e.getVeiculoId(), e.getCpfCliente(), e.getNomeCliente(), e.getTelefoneCliente(), e.getDataIntencao(), e.getStatus()));
    }

    @Override
    public List<IntencaoCompra> buscarPorVeiculoId(Long veiculoId) {
        return repository.findByVeiculoIdOrderByDataIntencaoAsc(veiculoId).stream()
                .map(e -> new IntencaoCompra(e.getId(), e.getVeiculoId(), e.getCpfCliente(), e.getNomeCliente(), e.getTelefoneCliente(), e.getDataIntencao(), e.getStatus()))
                .collect(Collectors.toList());
    }

    @Override
    public List<IntencaoCompra> buscarTodas() {
        return repository.findAll().stream()
                .map(e -> new IntencaoCompra(e.getId(), e.getVeiculoId(), e.getCpfCliente(), e.getNomeCliente(), e.getTelefoneCliente(), e.getDataIntencao(), e.getStatus()))
                .collect(Collectors.toList());
    }
}
