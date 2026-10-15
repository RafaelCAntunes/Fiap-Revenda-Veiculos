package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.HistoricoAlteracao;
import com.revenda.veiculos.domain.model.TipoAlteracao;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.in.EditarVeiculoUseCase;
import com.revenda.veiculos.domain.port.out.HistoricoRepositoryPort;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EditarVeiculoUseCaseImpl implements EditarVeiculoUseCase {

    private final VeiculoRepositoryPort veiculoRepository;
    private final HistoricoRepositoryPort historicoRepository;

    public EditarVeiculoUseCaseImpl(VeiculoRepositoryPort veiculoRepository, HistoricoRepositoryPort historicoRepository) {
        this.veiculoRepository = veiculoRepository;
        this.historicoRepository = historicoRepository;
    }

    @Override
    public Veiculo executar(Long id, Veiculo novosDados) {
        Veiculo veiculoExistente = veiculoRepository.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Veículo não encontrado com o ID: " + id));

        if (veiculoExistente.estaVendido()) {
            throw new IllegalStateException("Não é possível alterar dados de um veículo já vendido.");
        }

        List<String> alteracoes = new ArrayList<>();

        if (novosDados.getMarca() != null && !novosDados.getMarca().equals(veiculoExistente.getMarca())) {
            alteracoes.add(String.format("Marca: '%s' -> '%s'", veiculoExistente.getMarca(), novosDados.getMarca()));
            veiculoExistente.setMarca(novosDados.getMarca());
        }
        if (novosDados.getModelo() != null && !novosDados.getModelo().equals(veiculoExistente.getModelo())) {
            alteracoes.add(String.format("Modelo: '%s' -> '%s'", veiculoExistente.getModelo(), novosDados.getModelo()));
            veiculoExistente.setModelo(novosDados.getModelo());
        }
        if (novosDados.getAno() != null && !novosDados.getAno().equals(veiculoExistente.getAno())) {
            alteracoes.add(String.format("Ano: %d -> %d", veiculoExistente.getAno(), novosDados.getAno()));
            veiculoExistente.setAno(novosDados.getAno());
        }
        if (novosDados.getCor() != null && !novosDados.getCor().equals(veiculoExistente.getCor())) {
            alteracoes.add(String.format("Cor: '%s' -> '%s'", veiculoExistente.getCor(), novosDados.getCor()));
            veiculoExistente.setCor(novosDados.getCor());
        }
        if (novosDados.getPreco() != null && novosDados.getPreco().compareTo(veiculoExistente.getPreco()) != 0) {
            alteracoes.add(String.format("Preço: R$%.2f -> R$%.2f", veiculoExistente.getPreco(), novosDados.getPreco()));
            veiculoExistente.setPreco(novosDados.getPreco());
        }

        if (alteracoes.isEmpty()) {
            return veiculoExistente;
        }

        LocalDateTime agora = LocalDateTime.now();
        veiculoExistente.setDataUltimaAlteracao(agora);
        Veiculo veiculoAtualizado = veiculoRepository.salvar(veiculoExistente);

        String delta = "Alterações realizadas: " + String.join("; ", alteracoes);
        HistoricoAlteracao historico = new HistoricoAlteracao(null, veiculoAtualizado.getId(),
                TipoAlteracao.EDICAO, delta, agora);
        historicoRepository.registrar(historico);

        return veiculoAtualizado;
    }
}
