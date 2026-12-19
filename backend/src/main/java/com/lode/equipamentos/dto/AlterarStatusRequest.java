package com.lode.equipamentos.dto;

import com.lode.equipamentos.model.StatusEquipamento;
import jakarta.validation.constraints.NotNull;

public record AlterarStatusRequest(
        @NotNull(message = "O status é obrigatório") StatusEquipamento status
) {
}