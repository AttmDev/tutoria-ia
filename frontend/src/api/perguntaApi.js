import { API_URL } from "../utils/constants";

export async function enviarPergunta(texto, token) {
  const res = await fetch(`${API_URL}/api/perguntas`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      Authorization: `Bearer ${token}`,
    },
    body: JSON.stringify({ texto }),
  });
  if (!res.ok) throw new Error(`Erro ao enviar pergunta (HTTP ${res.status})`);
  return res.json(); // { correlationId }
}