package com.lode.equipamentos.controller;

import com.lode.equipamentos.dto.AlterarStatusRequest;
import com.lode.equipamentos.dto.EquipamentoRequest;
import com.lode.equipamentos.dto.EquipamentoResponse;
import com.lode.equipamentos.service.EquipamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipamentos")
public class EquipamentoController {

    private final EquipamentoService service;

    public EquipamentoController(EquipamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<EquipamentoResponse> listar() {
        return service.listar().stream()
                .map(EquipamentoResponse::de)
                .toList();
    }

    @GetMapping("/{id}")
    public EquipamentoResponse buscar(@PathVariable Long id) {
        return EquipamentoResponse.de(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<EquipamentoResponse> criar(@Valid @RequestBody EquipamentoRequest dados) {
        EquipamentoResponse criado = EquipamentoResponse.de(service.criar(dados));
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public EquipamentoResponse atualizar(@PathVariable Long id,
                                         @Valid @RequestBody EquipamentoRequest dados) {
        return EquipamentoResponse.de(service.atualizar(id, dados));
    }

    @PatchMapping("/{id}/status")
    public EquipamentoResponse alterarStatus(@PathVariable Long id,
                                             @Valid @RequestBody AlterarStatusRequest dados) {
        return EquipamentoResponse.de(service.alterarStatus(id, dados.status()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}