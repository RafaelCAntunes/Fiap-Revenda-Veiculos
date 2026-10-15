package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.HistoricoAlteracao;
import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.TipoAlteracao;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.in.CadastrarVeiculoUseCase;
import com.revenda.veiculos.domain.port.out.HistoricoRepositoryPort;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;

import java.time.LocalDateTime;

public class CadastrarVeiculoUseCaseImpl implements CadastrarVeiculoUseCase {

    private final VeiculoRepositoryPort veiculoRepository;
    private final HistoricoRepositoryPort historicoRepository;

    public CadastrarVeiculoUseCaseImpl(VeiculoRepositoryPort veiculoRepository, HistoricoRepositoryPort historicoRepository) {
        this.veiculoRepository = veiculoRepository;
        this.historicoRepository = historicoRepository;
    }

    @Override
    public Veiculo executar(Veiculo veiculo) {
        LocalDateTime agora = LocalDateTime.now();
        veiculo.setStatus(StatusVeiculo.DISPONIVEL);
        veiculo.setDataCadastro(agora);
        veiculo.setDataUltimaAlteracao(agora);

        Veiculo veiculoSalvo = veiculoRepository.salvar(veiculo);

        String delta = String.format("Cadastro inicial: Marca=%s, Modelo=%s, Ano=%d, Cor=%s, Preço=R$%.2f",
                veiculoSalvo.getMarca(), veiculoSalvo.getModelo(), veiculoSalvo.getAno(),
                veiculoSalvo.getCor(), veiculoSalvo.getPreco());

        HistoricoAlteracao historico = new HistoricoAlteracao(null, veiculoSalvo.getId(),
                TipoAlteracao.CADASTRO, delta, agora);
        historicoRepository.registrar(historico);

        return veiculoSalvo;
    }
}
