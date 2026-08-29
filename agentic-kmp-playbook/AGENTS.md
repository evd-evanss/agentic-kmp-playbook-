# AGENTS.md

Este arquivo é um mapa. Detalhes vivem nos documentos apontados abaixo.

## Leia primeiro
- `CONSTITUTION.md` - princípios obrigatórios.
- `docs/architecture.md` - boundaries KMP.
- `docs/adrs/` - decisões arquiteturais.
- `specs/<feature>/` - comportamento e plano da mudança atual.

## Workflow
1. Para mudança não trivial, confirme que existe `spec.md`.
2. Se houver decisão arquitetural nova, proponha/atualize ADR antes de implementar.
3. Execute tarefas de `tasks.md` em ordem, sem ampliar escopo silenciosamente.
4. Rode `./scripts/verify.sh`.
5. Atualize `evidence.md` com comandos executados e resultados.
6. Se requisito ou arquitetura mudar durante a execução, pare e atualize os artifacts antes de continuar.

## Regras KMP
- `commonMain` não importa `android.*`, UIKit/Foundation diretamente fora de adapters autorizados.
- Domain não depende de Ktor, SQLDelight, UI ou SDKs de plataforma.
- Erros de infraestrutura devem ser mapeados para modelos do app.
- APIs de segurança não podem ter fallback de sucesso implícito.

## Verificação
```bash
./scripts/verify.sh
```
