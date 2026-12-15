package com.revenda.veiculos.infra.scheduler;

import com.revenda.veiculos.domain.port.in.ExpirarPagamentosPendentesUseCase;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class PagamentoExpiracaoScheduler {

    private final ExpirarPagamentosPendentesUseCase expirarPagamentosPendentesUseCase;

    public PagamentoExpiracaoScheduler(ExpirarPagamentosPendentesUseCase expirarPagamentosPendentesUseCase) {
        this.expirarPagamentosPendentesUseCase = expirarPagamentosPendentesUseCase;
    }

    @Scheduled(fixedDelay = 60, timeUnit = TimeUnit.MINUTES)
    public void verificarPagamentosExpirados() {
        expirarPagamentosPendentesUseCase.executar();
    }
}
