package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.IntencaoCompra;
import com.revenda.veiculos.domain.model.StatusIntencao;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.in.RegistrarIntencaoCompraUseCase;
import com.revenda.veiculos.domain.port.out.IntencaoCompraRepositoryPort;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;

import java.time.LocalDateTime;

public class RegistrarIntencaoCompraUseCaseImpl implements RegistrarIntencaoCompraUseCase {

    private final VeiculoRepositoryPort veiculoRepository;
    private final IntencaoCompraRepositoryPort intencaoRepository;

    public RegistrarIntencaoCompraUseCaseImpl(VeiculoRepositoryPort veiculoRepository, IntencaoCompraRepositoryPort intencaoRepository) {
        this.veiculoRepository = veiculoRepository;
        this.intencaoRepository = intencaoRepository;
    }

    @Override
    public IntencaoCompra executar(Long veiculoId, String cpfCliente, String nomeCliente, String telefoneCliente) {
        Veiculo veiculo = veiculoRepository.buscarPorId(veiculoId)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado."));

        if (!veiculo.estaDisponivel()) {
            throw new IllegalStateException("Veículo não está mais disponível para venda.");
        }

        IntencaoCompra intencao = new IntencaoCompra(
                null,
                veiculoId,
                cpfCliente,
                nomeCliente,
                telefoneCliente,
                LocalDateTime.now(),
                StatusIntencao.PENDENTE
        );

        return intencaoRepository.salvar(intencao);
    }
}
