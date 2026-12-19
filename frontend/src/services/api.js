const API_URL = "http://localhost:8080/equipamentos";

export async function listarEquipamentos() {
  const resposta = await fetch(API_URL);
  if (!resposta.ok) {
    throw new Error("Falha ao buscar equipamentos");
  }
  return resposta.json();
}
export async function alterarStatus(id, status) {
  const resposta = await fetch(`${API_URL}/${id}/status`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ status }),
  });
  if (!resposta.ok) {
    throw new Error("Falha ao alterar status");
  }
  return resposta.json();
}
