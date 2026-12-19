package com.lode.equipamentos.exception;

public class EquipamentoNaoEncontradoException extends RuntimeException {

    public EquipamentoNaoEncontradoException(Long id) {
        super("Equipamento não encontrado: " + id);
    }
}