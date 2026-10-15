package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.Venda;
import com.revenda.veiculos.domain.port.in.ListarVendasUseCase;
import com.revenda.veiculos.domain.port.out.VendaRepositoryPort;

import java.util.List;

public class ListarVendasUseCaseImpl implements ListarVendasUseCase {

    private final VendaRepositoryPort vendaRepository;

    public ListarVendasUseCaseImpl(VendaRepositoryPort vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    @Override
    public List<Venda> executar() {
        return vendaRepository.buscarTodas();
    }
}
