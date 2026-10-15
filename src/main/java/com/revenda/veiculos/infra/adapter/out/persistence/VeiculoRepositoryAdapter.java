package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class VeiculoRepositoryAdapter implements VeiculoRepositoryPort {

    private final SpringDataVeiculoRepository repository;

    public VeiculoRepositoryAdapter(SpringDataVeiculoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Veiculo salvar(Veiculo veiculo) {
        VeiculoEntity entidade = paraEntidade(veiculo);
        VeiculoEntity salva = repository.save(entidade);
        return paraDominio(salva);
    }

    @Override
    public Optional<Veiculo> buscarPorId(Long id) {
        return repository.findById(id).map(this::paraDominio);
    }

    @Override
    public List<Veiculo> buscarPorStatusOrdenadoPorPrecoAsc(StatusVeiculo status) {
        return repository.findByStatusOrderByPrecoAsc(status).stream()
                .map(this::paraDominio)
                .collect(Collectors.toList());
    }

    private VeiculoEntity paraEntidade(Veiculo v) {
        VeiculoEntity e = new VeiculoEntity();
        e.setId(v.getId());
        e.setMarca(v.getMarca());
        e.setModelo(v.getModelo());
        e.setAno(v.getAno());
        e.setCor(v.getCor());
        e.setPreco(v.getPreco());
        e.setStatus(v.getStatus());
        e.setDataCadastro(v.getDataCadastro());
        e.setDataUltimaAlteracao(v.getDataUltimaAlteracao());
        return e;
    }

    private Veiculo paraDominio(VeiculoEntity e) {
        return new Veiculo(e.getId(), e.getMarca(), e.getModelo(), e.getAno(),
                e.getCor(), e.getPreco(), e.getStatus(), e.getDataCadastro(), e.getDataUltimaAlteracao());
    }
}
