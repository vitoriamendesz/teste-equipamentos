package com.lode.equipamentos.dto;

import com.lode.equipamentos.model.Equipamento;
import com.lode.equipamentos.model.StatusEquipamento;
import com.lode.equipamentos.model.TipoEquipamento;
import java.time.LocalDate;

public record EquipamentoResponse(
        Long id,
        String nome,
        TipoEquipamento tipo,
        LocalDate dataInstalacao,
        StatusEquipamento status
) {
    public static EquipamentoResponse de(Equipamento e) {
        return new EquipamentoResponse(
                e.getId(), e.getNome(), e.getTipo(), e.getDataInstalacao(), e.getStatus());
    }
}