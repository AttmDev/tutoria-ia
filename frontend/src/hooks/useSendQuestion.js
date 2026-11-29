import { useState, useCallback } from "react";
import { enviarPergunta } from "../api/perguntaApi";

export function useSendQuestion(token) {
  const [enviando, setEnviando] = useState(false);
  const [erro, setErro] = useState(null);

  const enviar = useCallback(
    async (texto) => {
      setEnviando(true);
      setErro(null);
      try {
        const { correlationId } = await enviarPergunta(texto, token);
        return correlationId;
      } catch (e) {
        setErro(e.message);
        return null;
      } finally {
        setEnviando(false);
      }
    },
    [token]
  );

  return { enviar, enviando, erro };
}