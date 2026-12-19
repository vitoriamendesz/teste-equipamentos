const API_URL = "http://localhost:8080/equipamentos";

export async function listarEquipamentos() {
  const resposta = await fetch(API_URL);
  if (!resposta.ok) {
    throw new Error("Falha ao buscar equipamentos");
  }
  return resposta.json();
}
