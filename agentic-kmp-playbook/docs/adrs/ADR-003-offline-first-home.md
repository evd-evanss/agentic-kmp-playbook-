# ADR-003 - Home offline-first

**Status:** accepted

## Contexto
A Home deve abrir com conteúdo útil mesmo em rede instável.

## Decisão
O cache local é fonte imediata de leitura. Remote atualiza em background. Falha de refresh não apaga conteúdo existente. Freshness é parte do estado.

## Consequências
- Necessário schema local e política de staleness.
- UI precisa distinguir vazio de conteúdo stale.
- Refresh deve ser deduplicado.
