# Project Constitution

1. **Spec before non-trivial code**: feature média/grande precisa de critérios observáveis antes da implementação.
2. **Shared code has no accidental platform dependency**: `commonMain` não importa APIs Android/Apple diretamente.
3. **Interfaces first**: use interfaces/factories para boundaries; `expect/actual` somente quando agrega clareza.
4. **Offline behavior is explicit**: cache, freshness e fallback são regras de produto/arquitetura.
5. **Security never silently degrades**: falha de biometria/autorização não vira sucesso implícito.
6. **Every task ends with evidence**: build/test/check ou prova documentada.
7. **Docs evolve with behavior**: spec/ADR/architecture mudam no mesmo change quando aplicável.
8. **Small diffs**: refactors fora de escopo viram mudanças separadas.
9. **Human checkpoint for high risk**: deploy, migração destrutiva, segredos, permissões e arquitetura irreversível exigem decisão humana.
10. **Repository is the source of operational context**: decisões importantes não podem viver apenas em chat.
