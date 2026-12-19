package com.lode.equipamentos.dto;

import com.lode.equipamentos.model.StatusEquipamento;
import com.lode.equipamentos.model.TipoEquipamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record EquipamentoRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotNull(message = "O tipo é obrigatório") TipoEquipamento tipo,
        @NotNull(message = "A data de instalação é obrigatória") LocalDate dataInstalacao,
        @NotNull(message = "O status é obrigatório") StatusEquipamento status
) {
}