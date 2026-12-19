package com.lode.equipamentos.service;

import com.lode.equipamentos.dto.EquipamentoRequest;
import com.lode.equipamentos.exception.EquipamentoNaoEncontradoException;
import com.lode.equipamentos.model.Equipamento;
import com.lode.equipamentos.model.StatusEquipamento;
import com.lode.equipamentos.model.TipoEquipamento;
import com.lode.equipamentos.repository.EquipamentoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipamentoServiceTest {

    @Mock
    private EquipamentoRepository repository;

    @InjectMocks
    private EquipamentoService service;

    @Test
    void naoDeveCadastrarEquipamentoSemNome() {
        EquipamentoRequest semNome = new EquipamentoRequest(
                null, TipoEquipamento.BOMBA, LocalDate.of(2024, 1, 10), StatusEquipamento.OPERACIONAL);

        assertThrows(IllegalArgumentException.class, () -> service.criar(semNome));
        verify(repository, never()).save(any());
    }

    @Test
    void naoDeveCadastrarEquipamentoComNomeEmBranco() {
        EquipamentoRequest nomeEmBranco = new EquipamentoRequest(
                "   ", TipoEquipamento.PAINEL, LocalDate.of(2024, 1, 10), StatusEquipamento.OPERACIONAL);

        assertThrows(IllegalArgumentException.class, () -> service.criar(nomeEmBranco));
        verify(repository, never()).save(any());
    }

    @Test
    void deveAlterarOStatusDoEquipamento() {
        Equipamento existente = new Equipamento();
        existente.setId(1L);
        existente.setNome("Bomba 01");
        existente.setStatus(StatusEquipamento.OPERACIONAL);

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(any(Equipamento.class))).thenAnswer(inv -> inv.getArgument(0));

        Equipamento resultado = service.alterarStatus(1L, StatusEquipamento.CRITICO);

        assertEquals(StatusEquipamento.CRITICO, resultado.getStatus());
        verify(repository).save(existente);
    }

    @Test
    void naoDeveAlterarStatusParaNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.alterarStatus(1L, null));
        verify(repository, never()).save(any());
    }

    @Test
    void deveLancarErroAoAlterarStatusDeEquipamentoInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EquipamentoNaoEncontradoException.class,
                () -> service.alterarStatus(99L, StatusEquipamento.CRITICO));
    }
}