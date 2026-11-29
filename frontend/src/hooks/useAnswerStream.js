import { useEffect, useRef, useState } from "react";
import { fetchEventSource } from "@microsoft/fetch-event-source";
import { API_URL } from "../utils/constants";

export function useAnswerStream(onResposta) {
  const [conectado, setConectado] = useState(false);

  // guarda o callback mais recente sem reabrir a conexão a cada render
  const callbackRef = useRef(onResposta);
  useEffect(() => {
    callbackRef.current = onResposta;
  }, [onResposta]);

  useEffect(() => {
    const controller = new AbortController();

    fetchEventSource(`${API_URL}/api/stream`, {
      signal: controller.signal,
      openWhenHidden: true, // não fecha o stream quando a aba perde o foco
      onopen: async (res) => {
        if (!res.ok)
          throw new Error(`Falha ao abrir stream (HTTP ${res.status})`);
      },
      onmessage: (ev) => {
        if (ev.event === "conectado") {
          setConectado(true);
        } else if (ev.event === "resposta") {
          callbackRef.current(JSON.parse(ev.data));
        }
      },
      onclose: () => setConectado(false),
      onerror: (err) => {
        setConectado(false);
        console.warn("Erro no stream, tentando reconectar...", err);
        // retornar sem lançar faz a biblioteca reconectar sozinha
      },
    });

    return () => controller.abort();
  }, []);

  return { conectado };
}
