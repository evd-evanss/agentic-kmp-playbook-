# Feature 002 - Transferência com autorização biométrica

## Cenários

### B1 - biometria exigida e aprovada
Given a policy exige biometria, when o sistema aprova, then a transferência pode ser enviada.

### B2 - rejeitada
Given a policy exige biometria, when o sistema rejeita, then nenhuma chamada de transferência ocorre.

### B3 - indisponível
Given a policy exige biometria, when biometria está indisponível, then o resultado é explícito e segue o fallback definido pelo produto; nunca aprovar silenciosamente.
