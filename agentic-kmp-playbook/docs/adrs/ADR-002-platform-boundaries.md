# ADR-002 - APIs de plataforma atrás de contratos

**Status:** accepted

## Decisão
Biometria, secure storage, push e analytics ficam atrás de interfaces comuns. Preferimos interfaces + DI; expect/actual é usado principalmente para factories/bootstrap quando necessário.

## Consequências
- commonTest usa fakes.
- SDKs não contaminam domain.
- Diferenças de plataforma permanecem explícitas nos source sets apropriados.
