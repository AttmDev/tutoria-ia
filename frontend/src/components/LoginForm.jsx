import { useState } from "react";
import { login } from "../api/authApi";

export default function LoginForm({ onLogin }) {
  const [usuario, setUsuario] = useState("");
  const [senha, setSenha] = useState("");
  const [erro, setErro] = useState(null);

  async function handleSubmit(e) {
    e.preventDefault();
    setErro(null);
    try {
      const { token, usuario: u } = await login(usuario, senha);
      onLogin(token, u);
    } catch (err) {
      setErro(err.message);
    }
  }

  return (
    <div className="flex h-screen items-center justify-center">
      <form
        onSubmit={handleSubmit}
        className="flex w-80 flex-col gap-3 rounded-xl border border-gray-200 p-6"
      >
        <h1 className="text-lg font-semibold">Entrar</h1>
        <input
          value={usuario}
          onChange={(e) => setUsuario(e.target.value)}
          placeholder="Usuário"
          className="rounded-lg border border-gray-300 px-3 py-2"
        />
        <input
          type="password"
          value={senha}
          onChange={(e) => setSenha(e.target.value)}
          placeholder="Senha"
          className="rounded-lg border border-gray-300 px-3 py-2"
        />
        {erro && <p className="text-sm text-red-700">{erro}</p>}
        <button
          type="submit"
          className="rounded-lg bg-blue-600 py-2 text-white hover:bg-blue-700"
        >
          Entrar
        </button>
      </form>
    </div>
  );
}
