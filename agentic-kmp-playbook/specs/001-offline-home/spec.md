# Feature 001 - Home offline-first

## Problema
Usuários em rede instável não devem esperar uma chamada remota para visualizar o último estado válido da Home.

## Escopo
- Saldo e últimas transações.
- Leitura de cache.
- Refresh em background.
- Estado de freshness/erro.

## Fora de escopo
- Paginação histórica.
- Transferências.
- Push.

## Cenários

### S1 - cache válido
**Given** existe snapshot local válido
**When** a Home abre
**Then** o snapshot é emitido imediatamente sem aguardar rede
**And** um refresh é iniciado em background.

### S2 - refresh falha
**Given** a UI já mostra cache
**When** o refresh remoto falha
**Then** o conteúdo continua visível
**And** freshness passa a indicar `RefreshFailed`.

### S3 - cache vazio e offline
**Given** não existe cache
**When** a Home abre sem rede
**Then** o estado vazio/offline é explícito
**And** nenhum dado inventado é exibido.

## Evidências obrigatórias
- commonTest para S1, S2 e S3.
- teste do mapper remote -> local.
- log/metric de duração do refresh sem payload sensível.
