package com.lode.equipamentos.service;

import com.lode.equipamentos.dto.EquipamentoRequest;
import com.lode.equipamentos.exception.EquipamentoNaoEncontradoException;
import com.lode.equipamentos.model.Equipamento;
import com.lode.equipamentos.model.StatusEquipamento;
import com.lode.equipamentos.repository.EquipamentoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {

    private final EquipamentoRepository repository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.repository = repository;
    }

    public List<Equipamento> listar() {
        return repository.findAll(Sort.by("id"));
    }

    public Equipamento buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EquipamentoNaoEncontradoException(id));
    }

    public Equipamento criar(EquipamentoRequest dados) {
        validarNome(dados.nome());
        Equipamento equipamento = new Equipamento();
        preencher(equipamento, dados);
        return repository.save(equipamento);
    }

    public Equipamento atualizar(Long id, EquipamentoRequest dados) {
        validarNome(dados.nome());
        Equipamento equipamento = buscarPorId(id);
        preencher(equipamento, dados);
        return repository.save(equipamento);
    }

    public Equipamento alterarStatus(Long id, StatusEquipamento novoStatus) {
        if (novoStatus == null) {
            throw new IllegalArgumentException("O status é obrigatório");
        }
        Equipamento equipamento = buscarPorId(id);
        equipamento.setStatus(novoStatus);
        return repository.save(equipamento);
    }

    public void remover(Long id) {
        Equipamento equipamento = buscarPorId(id);
        repository.delete(equipamento);
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do equipamento é obrigatório");
        }
    }

    private void preencher(Equipamento equipamento, EquipamentoRequest dados) {
        equipamento.setNome(dados.nome().trim());
        equipamento.setTipo(dados.tipo());
        equipamento.setDataInstalacao(dados.dataInstalacao());
        equipamento.setStatus(dados.status());
    }
}