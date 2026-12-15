package com.revenda.veiculos.infra.config;

import com.revenda.veiculos.domain.port.out.*;
import com.revenda.veiculos.domain.usecase.*;
import com.revenda.veiculos.infra.security.JwtTokenService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class HexagonalBeanConfig {

    @Bean
    public CadastrarVeiculoUseCaseImpl cadastrarVeiculoUseCase(VeiculoRepositoryPort v, HistoricoRepositoryPort h) {
        return new CadastrarVeiculoUseCaseImpl(v, h);
    }

    @Bean
    public EditarVeiculoUseCaseImpl editarVeiculoUseCase(VeiculoRepositoryPort v, HistoricoRepositoryPort h) {
        return new EditarVeiculoUseCaseImpl(v, h);
    }

    @Bean
    public RegistrarIntencaoCompraUseCaseImpl registrarIntencaoCompraUseCase(VeiculoRepositoryPort v, IntencaoCompraRepositoryPort i) {
        return new RegistrarIntencaoCompraUseCaseImpl(v, i);
    }

    @Bean
    public IniciarPagamentoVendaUseCaseImpl iniciarPagamentoVendaUseCase(IntencaoCompraRepositoryPort i,
                                                                         VeiculoRepositoryPort v,
                                                                         PagamentoRepositoryPort p,
                                                                         HistoricoRepositoryPort h,
                                                                         GatewayPagamentoPort g) {
        return new IniciarPagamentoVendaUseCaseImpl(i, v, p, h, g);
    }

    @Bean
    public ProcessarWebhookPagamentoUseCaseImpl processarWebhookPagamentoUseCase(PagamentoRepositoryPort p,
                                                                                 IntencaoCompraRepositoryPort i,
                                                                                 VeiculoRepositoryPort v,
                                                                                 VendaRepositoryPort vend,
                                                                                 HistoricoRepositoryPort h) {
        return new ProcessarWebhookPagamentoUseCaseImpl(p, i, v, vend, h);
    }

    @Bean
    public ExpirarPagamentosPendentesUseCaseImpl expirarPagamentosPendentesUseCase(PagamentoRepositoryPort p,
                                                                                 IntencaoCompraRepositoryPort i,
                                                                                 VeiculoRepositoryPort v,
                                                                                 HistoricoRepositoryPort h) {
        return new ExpirarPagamentosPendentesUseCaseImpl(p, i, v, h);
    }

    @Bean
    public ListarVitrineUseCaseImpl listarVitrineUseCase(VeiculoRepositoryPort v) {
        return new ListarVitrineUseCaseImpl(v);
    }

    @Bean
    public ListarVeiculosVendidosUseCaseImpl listarVeiculosVendidosUseCase(VeiculoRepositoryPort v) {
        return new ListarVeiculosVendidosUseCaseImpl(v);
    }

    @Bean
    public ListarIntencoesCompraUseCaseImpl listarIntencoesCompraUseCase(IntencaoCompraRepositoryPort i) {
        return new ListarIntencoesCompraUseCaseImpl(i);
    }

    @Bean
    public ListarVendasUseCaseImpl listarVendasUseCase(VendaRepositoryPort v) {
        return new ListarVendasUseCaseImpl(v);
    }

    @Bean
    public AutenticarUsuarioUseCaseImpl autenticarUsuarioUseCase(UsuarioRepositoryPort u, JwtTokenService jwtTokenService) {
        return new AutenticarUsuarioUseCaseImpl(u, jwtTokenService);
    }
}
