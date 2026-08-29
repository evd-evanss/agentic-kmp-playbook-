# Agentic KMP Playbook

Repositório complementar ao livro **Do Caos ao Sistema - Engenharia Agêntica aplicada a apps Android + iOS com Kotlin Multiplatform**.

## Objetivo

Transformar coding agents em participantes previsíveis do ciclo de engenharia usando contexto persistente, Spec-Driven Development, ADRs, tarefas pequenas, testes e gates de CI.

## Quickstart

1. Leia `CONSTITUTION.md` e `AGENTS.md`.
2. Abra `specs/001-offline-home/spec.md`.
3. Compare `plan.md` e `tasks.md`.
4. Use os templates em `templates/` para sua próxima feature.
5. Rode `./scripts/verify.sh` antes de concluir uma tarefa.
6. Consulte `docs/handbook.md` para a explicação completa.

## Publicar no GitHub

```bash
git init
git add .
git commit -m "docs: add agentic KMP playbook"
gh repo create agentic-kmp-playbook --public --source=. --remote=origin --push
```

> Antes de tornar público, revise nomes, políticas internas, licenças e qualquer informação sensível.
