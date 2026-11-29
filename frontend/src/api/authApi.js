import { API_URL } from "../utils/constants";

export async function login(usuario, senha) {
  const res = await fetch(`${API_URL}/api/auth/login`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ usuario, senha }),
  });
  if (!res.ok) throw new Error("Usuário ou senha inválidos");
  return res.json(); // { token, usuario }
}