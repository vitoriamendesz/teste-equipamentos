<script setup>
import { computed, onMounted, ref } from "vue";
import EquipamentoCard from "./components/EquipamentoCard.vue";
import { alterarStatus, listarEquipamentos } from "./services/api";

const equipamentos = ref([]);
const busca = ref("");
const carregando = ref(true);
const erro = ref("");
const erroAcao = ref("");

function normalizar(texto) {
  return texto
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .toLowerCase();
}

const equipamentosFiltrados = computed(() => {
  const termo = normalizar(busca.value.trim());
  return equipamentos.value.filter((e) => normalizar(e.nome).includes(termo));
});

async function aoAlterarStatus(id, novoStatus) {
  try {
    const atualizado = await alterarStatus(id, novoStatus);
    const indice = equipamentos.value.findIndex((e) => e.id === id);
    if (indice !== -1) {
      equipamentos.value[indice] = atualizado;
    }
    erroAcao.value = "";
  } catch {
    erroAcao.value = "Não foi possível alterar o status. Tente novamente.";
  }
}

onMounted(async () => {
  try {
    equipamentos.value = await listarEquipamentos();
  } catch {
    erro.value =
      "Não foi possível carregar os equipamentos. Verifique se o backend está rodando.";
  } finally {
    carregando.value = false;
  }
});
</script>

<template>
  <main class="container">
    <h1>Equipamentos</h1>

    <input
      v-model="busca"
      type="search"
      class="busca"
      placeholder="Buscar equipamento por nome..."
    />

    <p v-if="erroAcao" class="erro">{{ erroAcao }}</p>

    <p v-if="carregando">Carregando...</p>
    <p v-else-if="erro" class="erro">{{ erro }}</p>
    <p v-else-if="equipamentosFiltrados.length === 0">
      Nenhum equipamento encontrado.
    </p>

    <section v-else class="grade">
      <EquipamentoCard
        v-for="e in equipamentosFiltrados"
        :key="e.id"
        :equipamento="e"
        @alterar-status="aoAlterarStatus"
      />
    </section>
  </main>
</template>

<style scoped>
.container {
  max-width: 960px;
  margin: 0 auto;
  padding: 24px 16px;
}

h1 {
  margin: 0 0 16px;
}

.busca {
  width: 100%;
  padding: 10px 12px;
  margin-bottom: 20px;
  font-size: 1rem;
  border: 1px solid #d1d5db;
  border-radius: 8px;
}

.grade {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
  gap: 16px;
}

.erro {
  color: #b91c1c;
}
</style>
