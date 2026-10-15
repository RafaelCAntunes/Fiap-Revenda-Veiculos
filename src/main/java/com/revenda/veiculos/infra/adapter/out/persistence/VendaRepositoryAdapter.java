package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.Venda;
import com.revenda.veiculos.domain.port.out.VendaRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class VendaRepositoryAdapter implements VendaRepositoryPort {

    private final SpringDataVendaRepository repository;

    public VendaRepositoryAdapter(SpringDataVendaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Venda salvar(Venda v) {
        VendaEntity e = new VendaEntity();
        e.setId(v.getId());
        e.setVeiculoId(v.getVeiculoId());
        e.setIntencaoCompraId(v.getIntencaoCompraId());
        e.setCpfComprador(v.getCpfComprador());
        e.setNomeCliente(v.getNomeCliente());
        e.setTelefoneCliente(v.getTelefoneCliente());
        e.setValorVenda(v.getValorVenda());
        e.setDataVenda(v.getDataVenda());

        VendaEntity salva = repository.save(e);
        return new Venda(salva.getId(), salva.getVeiculoId(), salva.getIntencaoCompraId(), salva.getCpfComprador(), salva.getNomeCliente(), salva.getTelefoneCliente(), salva.getValorVenda(), salva.getDataVenda());
    }

    @Override
    public List<Venda> buscarTodas() {
        return repository.findAll().stream()
                .map(e -> new Venda(e.getId(), e.getVeiculoId(), e.getIntencaoCompraId(), e.getCpfComprador(), e.getNomeCliente(), e.getTelefoneCliente(), e.getValorVenda(), e.getDataVenda()))
                .collect(Collectors.toList());
    }
}
