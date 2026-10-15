package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.IntencaoCompra;
import com.revenda.veiculos.domain.port.in.ListarIntencoesCompraUseCase;
import com.revenda.veiculos.domain.port.out.IntencaoCompraRepositoryPort;

import java.util.List;

public class ListarIntencoesCompraUseCaseImpl implements ListarIntencoesCompraUseCase {

    private final IntencaoCompraRepositoryPort intencaoRepository;

    public ListarIntencoesCompraUseCaseImpl(IntencaoCompraRepositoryPort intencaoRepository) {
        this.intencaoRepository = intencaoRepository;
    }

    @Override
    public List<IntencaoCompra> executar() {
        return intencaoRepository.buscarTodas();
    }
}
