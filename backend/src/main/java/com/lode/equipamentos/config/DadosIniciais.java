package com.lode.equipamentos.config;

import com.lode.equipamentos.model.Equipamento;
import com.lode.equipamentos.model.StatusEquipamento;
import com.lode.equipamentos.model.TipoEquipamento;
import com.lode.equipamentos.repository.EquipamentoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DadosIniciais {

    @Bean
    CommandLineRunner carregarDados(EquipamentoRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(criar("Bomba Submersa 01", TipoEquipamento.BOMBA,
                    LocalDate.of(2023, 5, 10), StatusEquipamento.OPERACIONAL));
            repository.save(criar("Painel de Comando A", TipoEquipamento.PAINEL,
                    LocalDate.of(2022, 11, 2), StatusEquipamento.MANUTENCAO_NECESSARIA));
            repository.save(criar("Tubulação Principal", TipoEquipamento.TUBULACAO,
                    LocalDate.of(2021, 8, 20), StatusEquipamento.CRITICO));
        };
    }

    private Equipamento criar(String nome, TipoEquipamento tipo,
                              LocalDate dataInstalacao, StatusEquipamento status) {
        Equipamento equipamento = new Equipamento();
        equipamento.setNome(nome);
        equipamento.setTipo(tipo);
        equipamento.setDataInstalacao(dataInstalacao);
        equipamento.setStatus(status);
        return equipamento;
    }
}