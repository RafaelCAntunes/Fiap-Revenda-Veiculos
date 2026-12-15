package com.revenda.veiculos.infra.adapter.in.rest;

import com.revenda.veiculos.domain.model.Pagamento;
import com.revenda.veiculos.domain.port.in.ProcessarWebhookPagamentoUseCase;
import com.revenda.veiculos.infra.adapter.in.rest.dto.WebhookPagamentoRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/webhooks")
public class PagamentoWebhookController {

    private final ProcessarWebhookPagamentoUseCase processarWebhookPagamentoUseCase;

    public PagamentoWebhookController(ProcessarWebhookPagamentoUseCase processarWebhookPagamentoUseCase) {
        this.processarWebhookPagamentoUseCase = processarWebhookPagamentoUseCase;
    }

    @PostMapping("/pagamento")
    public ResponseEntity<Pagamento> receberNotificacaoPagamento(@Valid @RequestBody WebhookPagamentoRequestDTO dto) {
        Pagamento pagamentoAtualizado = processarWebhookPagamentoUseCase.executar(dto.codigoPagamento(), dto.status());
        return ResponseEntity.ok(pagamentoAtualizado);
    }
}
