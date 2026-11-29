import { useState } from "react";
import LoginForm from "./components/LoginForm";
import Chat from "./Chat";

export default function App() {
  const [sessao, setSessao] = useState(null); // { token, usuario }

  if (!sessao) {
    return (
      <LoginForm onLogin={(token, usuario) => setSessao({ token, usuario })} />
    );
  }

  return <Chat token={sessao.token} usuario={sessao.usuario} />;
}
