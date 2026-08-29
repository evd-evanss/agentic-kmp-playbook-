# Arquitetura KMP

## Estratégia de compartilhamento

O exemplo compartilha **domain + data + parte da presentation**. A UI pode ser Compose Multiplatform ou nativa; isso é uma decisão de produto/time, não uma obrigação do framework.

## Boundaries

- `domain`: modelos, use cases, contratos. Sem Ktor/SQLDelight/UI.
- `data`: repositories, remote/local data sources, mappers.
- `presentation`: state holders e reducers.
- `platform`: biometria, Keychain/Keystore, push, analytics SDK.
- `ui`: Compose Multiplatform ou entry points nativos.

## Fluxo offline-first

1. UI observa cache local.
2. Repository tenta refresh.
3. Remote payload é validado e persistido.
4. UI recebe novo estado.
5. Em erro remoto, cache existente permanece visível e o estado registra degradação.
