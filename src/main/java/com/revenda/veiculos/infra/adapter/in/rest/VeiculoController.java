package com.revenda.veiculos.infra.adapter.in.rest;

import com.revenda.veiculos.domain.model.*;
import com.revenda.veiculos.domain.port.in.*;
import com.revenda.veiculos.domain.port.out.HistoricoRepositoryPort;
import com.revenda.veiculos.domain.port.out.PagamentoRepositoryPort;
import com.revenda.veiculos.infra.adapter.in.rest.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/veiculos")
public class VeiculoController {

    private final CadastrarVeiculoUseCase cadastrarVeiculoUseCase;
    private final EditarVeiculoUseCase editarVeiculoUseCase;
    private final ListarVitrineUseCase listarVitrineUseCase;
    private final ListarVeiculosVendidosUseCase listarVeiculosVendidosUseCase;
    private final RegistrarIntencaoCompraUseCase registrarIntencaoCompraUseCase;
    private final IniciarPagamentoVendaUseCase iniciarPagamentoVendaUseCase;
    private final ListarIntencoesCompraUseCase listarIntencoesCompraUseCase;
    private final ListarVendasUseCase listarVendasUseCase;
    private final HistoricoRepositoryPort historicoRepository;
    private final PagamentoRepositoryPort pagamentoRepository;

    public VeiculoController(CadastrarVeiculoUseCase cadastrarVeiculoUseCase,
                             EditarVeiculoUseCase editarVeiculoUseCase,
                             ListarVitrineUseCase listarVitrineUseCase,
                             ListarVeiculosVendidosUseCase listarVeiculosVendidosUseCase,
                             RegistrarIntencaoCompraUseCase registrarIntencaoCompraUseCase,
                             IniciarPagamentoVendaUseCase iniciarPagamentoVendaUseCase,
                             ListarIntencoesCompraUseCase listarIntencoesCompraUseCase,
                             ListarVendasUseCase listarVendasUseCase,
                             HistoricoRepositoryPort historicoRepository,
                             PagamentoRepositoryPort pagamentoRepository) {
        this.cadastrarVeiculoUseCase = cadastrarVeiculoUseCase;
        this.editarVeiculoUseCase = editarVeiculoUseCase;
        this.listarVitrineUseCase = listarVitrineUseCase;
        this.listarVeiculosVendidosUseCase = listarVeiculosVendidosUseCase;
        this.registrarIntencaoCompraUseCase = registrarIntencaoCompraUseCase;
        this.iniciarPagamentoVendaUseCase = iniciarPagamentoVendaUseCase;
        this.listarIntencoesCompraUseCase = listarIntencoesCompraUseCase;
        this.listarVendasUseCase = listarVendasUseCase;
        this.historicoRepository = historicoRepository;
        this.pagamentoRepository = pagamentoRepository;
    }

    @PostMapping
    public ResponseEntity<Veiculo> cadastrar(@Valid @RequestBody VeiculoRequestDTO dto) {
        Veiculo v = new Veiculo(null, dto.marca(), dto.modelo(), dto.ano(), dto.cor(), dto.preco(), null, null, null);
        return ResponseEntity.status(HttpStatus.CREATED).body(cadastrarVeiculoUseCase.executar(v));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Veiculo> editar(@PathVariable Long id, @RequestBody VeiculoRequestDTO dto) {
        Veiculo v = new Veiculo(null, dto.marca(), dto.modelo(), dto.ano(), dto.cor(), dto.preco(), null, null, null);
        return ResponseEntity.ok(editarVeiculoUseCase.executar(id, v));
    }

    @GetMapping("/vitrine")
    public ResponseEntity<List<Veiculo>> vitrine() {
        return ResponseEntity.ok(listarVitrineUseCase.executar());
    }

    @GetMapping("/vendidos")
    public ResponseEntity<List<Veiculo>> vendidos() {
        return ResponseEntity.ok(listarVeiculosVendidosUseCase.executar());
    }

    @GetMapping("/intencoes-compra")
    public ResponseEntity<List<IntencaoCompra>> listarIntencoes() {
        return ResponseEntity.ok(listarIntencoesCompraUseCase.executar());
    }

    @GetMapping("/vendas")
    public ResponseEntity<List<Venda>> listarVendas() {
        return ResponseEntity.ok(listarVendasUseCase.executar());
    }

    @PostMapping("/intencao-compra")
    public ResponseEntity<IntencaoCompra> intencaoCompra(@Valid @RequestBody IntencaoCompraRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registrarIntencaoCompraUseCase.executar(dto.veiculoId(), dto.cpfCliente(), dto.nomeCliente(), dto.telefoneCliente()));
    }

    @PostMapping("/iniciar-pagamento")
    public ResponseEntity<Pagamento> iniciarPagamento(@Valid @RequestBody IniciarPagamentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(iniciarPagamentoVendaUseCase.executar(dto.intencaoCompraId()));
    }

    @GetMapping("/pagamentos/{codigoPagamento}")
    public ResponseEntity<Pagamento> consultarPagamento(@PathVariable String codigoPagamento) {
        return pagamentoRepository.buscarPorCodigoPagamento(codigoPagamento)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/historico")
    public ResponseEntity<List<HistoricoAlteracao>> historico(@PathVariable Long id) {
        return ResponseEntity.ok(historicoRepository.buscarPorVeiculo(id));
    }
}
