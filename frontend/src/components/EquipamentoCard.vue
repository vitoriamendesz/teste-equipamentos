<script setup>
import { computed } from "vue";

const props = defineProps({
  equipamento: { type: Object, required: true },
});

const emit = defineEmits(["alterar-status"]);

const STATUS = {
  OPERACIONAL: { texto: "Operacional", classe: "operacional" },
  MANUTENCAO_NECESSARIA: {
    texto: "Manutenção necessária",
    classe: "manutencao",
  },
  CRITICO: { texto: "Crítico", classe: "critico" },
};

const TIPOS = {
  BOMBA: "Bomba",
  PAINEL: "Painel",
  TUBULACAO: "Tubulação",
};

const status = computed(
  () =>
    STATUS[props.equipamento.status] ?? {
      texto: props.equipamento.status,
      classe: "",
    },
);

const tipo = computed(
  () => TIPOS[props.equipamento.tipo] ?? props.equipamento.tipo,
);

const dataInstalacao = computed(() => {
  if (!props.equipamento.dataInstalacao) return "—";
  const [ano, mes, dia] = props.equipamento.dataInstalacao.split("-");
  return `${dia}/${mes}/${ano}`;
});
</script>

<template>
  <article class="card" :class="status.classe">
    <header>
      <h2>{{ equipamento.nome }}</h2>
      <span class="badge">{{ status.texto }}</span>
    </header>
    <p><strong>Tipo:</strong> {{ tipo }}</p>
    <p><strong>Instalado em:</strong> {{ dataInstalacao }}</p>

    <label class="acao">
      Alterar status:
      <select
        :value="equipamento.status"
        @change="emit('alterar-status', equipamento.id, $event.target.value)"
      >
        <option v-for="(info, chave) in STATUS" :key="chave" :value="chave">
          {{ info.texto }}
        </option>
      </select>
    </label>
  </article>
</template>

<style scoped>
.card {
  background: #fff;
  border-radius: 10px;
  padding: 16px;
  border-left: 6px solid #9ca3af;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.12);
}

.card header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  gap: 8px;
  margin-bottom: 8px;
}

h2 {
  font-size: 1.05rem;
  margin: 0;
}

p {
  margin: 4px 0;
  color: #374151;
  font-size: 0.9rem;
}

.badge {
  font-size: 0.75rem;
  font-weight: 600;
  padding: 4px 10px;
  border-radius: 999px;
  white-space: nowrap;
}

.operacional {
  background: #f0fdf4;
  border-left-color: #16a34a;
}
.operacional .badge {
  background: #dcfce7;
  color: #166534;
}

.manutencao {
  background: #fffbeb;
  border-left-color: #d97706;
}
.manutencao .badge {
  background: #fef3c7;
  color: #92400e;
}

.critico {
  background: #fef2f2;
  border-left-color: #dc2626;
}
.critico .badge {
  background: #dc2626;
  color: #fff;
}

.acao {
  display: block;
  margin-top: 12px;
  font-size: 0.8rem;
  color: #374151;
}

.acao select {
  margin-left: 6px;
  padding: 4px 6px;
  border: 1px solid #d1d5db;
  border-radius: 6px;
  background: #fff;
}
</style>
