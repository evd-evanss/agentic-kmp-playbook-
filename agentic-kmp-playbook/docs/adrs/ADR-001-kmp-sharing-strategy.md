# ADR-001 - Estratégia de compartilhamento KMP

**Status:** accepted

## Contexto
Precisamos entregar Android e iOS com regras idênticas, mantendo liberdade para integrações nativas.

## Opções
1. Compartilhar apenas data/domain.
2. Compartilhar data/domain/presentation.
3. Compartilhar também UI.

## Decisão
O baseline compartilha data/domain/presentation. UI pode ser compartilhada por feature quando trouxer benefício claro.

## Consequências
- Regras e estado permanecem consistentes.
- Android/iOS podem preservar UIs específicas.
- Exige contratos Swift-friendly e testes nos dois targets.
