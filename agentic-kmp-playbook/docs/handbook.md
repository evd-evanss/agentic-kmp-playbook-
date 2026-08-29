# Do Caos ao Sistema

## Engenharia agêntica aplicada a apps Android + iOS com Kotlin Multiplatform


# Introdução - por que este livro existe

A IA para desenvolvimento mudou a restrição principal do trabalho de software. Digitar código deixou de ser o gargalo em muitas tarefas; compreender o problema, preservar contexto, definir fronteiras e provar que a mudança está correta passaram a importar ainda mais. Este livro apresenta uma forma operacional de trabalhar com coding agents sem transformar velocidade em caos.


## O problema que vamos resolver

Vibe coding funciona muito bem para protótipos pequenos porque reduz o custo de experimentar. Em bases reais, porém, um agente pode produzir dezenas de arquivos antes de o time perceber que a interpretação do requisito estava errada. A saída não é desacelerar a IA: é construir um sistema de engenharia que faça a velocidade atravessar etapas de intenção, especificação, arquitetura, execução e verificação.


## O que você será capaz de fazer

Ao final, você terá um playbook para iniciar ou adaptar um repositório KMP, registrar princípios, escrever especificações executáveis, criar ADRs, dividir tarefas para agentes, implementar uma feature offline-first, integrar APIs de plataforma, automatizar qualidade no GitHub Actions e publicar o próprio workflow como um repositório reaproveitável.


## Terminologia: KMP não é WebView

Neste material usamos 'app híbrido' no sentido informal de um produto Android+iOS com código compartilhado. Tecnicamente, Kotlin Multiplatform é uma tecnologia multiplataforma: o mesmo código Kotlin é compilado para os targets e pode compartilhar somente lógica, lógica+ViewModel ou também UI com Compose Multiplatform. Essa flexibilidade é uma das características centrais do KMP. [S8][S9][S12]


# 1. Do vibe coding à engenharia agêntica

O salto de qualidade acontece quando deixamos de tratar o agente como uma caixa de chat e passamos a tratá-lo como um participante do sistema de engenharia.


## Workflows e agents não são a mesma coisa

A Anthropic diferencia workflows - caminhos pré-definidos que orquestram modelos e ferramentas - de agents, nos quais o modelo decide dinamicamente como atingir o objetivo. Para desenvolvimento de software, o melhor ponto de partida costuma ser um workflow explícito e previsível; autonomia cresce depois que os gates estão maduros. [S1]


## O repositório como system of record

Em um relato de 2026, a OpenAI descreveu uma base construída com agentes na qual o conhecimento útil vive em docs/ estruturados e um AGENTS.md curto funciona como mapa. A ideia importante não é copiar a estrutura literalmente, mas tornar o repositório legível para humanos e agentes. [S2]


## Harness engineering

Harness é o conjunto de contexto, ferramentas, testes, checks, ambientes e feedback que canaliza o agente. Um modelo melhor ajuda; um harness melhor transforma esse modelo em trabalho reproduzível. Em vez de perguntar 'qual prompt mágico?', pergunte 'qual informação precisa estar persistente e qual evidência prova a conclusão?'


## Autonomia progressiva

Não comece permitindo deploy, acesso a segredos e alterações destrutivas. Dê autonomia para tarefas reversíveis e aumente permissões à medida que build, testes, observabilidade e revisão demonstrem confiabilidade. Esse princípio é coerente com práticas de governança de agentes em produção. [S3]


# 2. O que empresas e ferramentas estão convergindo em fazer

Não existe um único método vencedor, mas há uma convergência clara em torno de contexto persistente, planejamento explícito, tarefas pequenas, agentes especializados e verificações automatizadas.


## GitHub Spec Kit

O Spec Kit formaliza um fluxo Spec -> Plan -> Tasks -> Implement e oferece comandos/integrações para diversos coding agents. O ponto mais valioso é transformar cada fase em artefato Markdown que alimenta a fase seguinte, reduzindo dependência de conversa efêmera. [S4][S5]


## Kiro

A AWS descreve specs, steering files e hooks. Steering é contexto persistente; specs estruturam uma feature; hooks automatizam reações a eventos. Isso mostra a mesma direção: conhecimento versionado + automação orientada a eventos. [S7]


## Anthropic

Os padrões orchestrator-workers e evaluator-optimizer aparecem como blocos simples para tarefas complexas. Em software, um orquestrador pode decompor uma mudança em trabalho paralelo, enquanto um avaliador separado compara a saída contra critérios objetivos. [S1]


## OpenAI / Codex

Práticas relatadas incluem AGENTS.md, tarefas bem delimitadas, ambiente reproduzível, comandos de teste confiáveis e feedback do agente devolvido ao repositório em forma de documentação ou tooling. [S2][S20]


## Thoughtworks

A leitura de SDD pela Thoughtworks reforça que uma boa spec descreve comportamento externo, restrições e invariantes, e pode usar linguagem de domínio e cenários Given/When/Then. [S6]


# 3. Fundamentos KMP para quem vai aplicar o método

KMP não obriga uma arquitetura única. A decisão mais importante é quanto compartilhar - e essa decisão deve ser registrada, porque afeta experiência de desenvolvimento, fronteiras de UI e integração com iOS.


## Três estratégias úteis

A documentação atual de Kotlin apresenta explicitamente níveis diferentes de compartilhamento: UI e ViewModel compartilhados; ViewModel compartilhado com UI específica por plataforma; ou apenas data/repository compartilhados, mantendo ViewModels e UI nativos. [S9]


## Adoção incremental é legítima

KMP pode começar em uma biblioteca, regra de negócio, sincronização ou feature isolada. Casos de produção mostram adoção gradual. Cash App, por exemplo, valorizou shared business/native UI e fez rollout controlado, inclusive com feature flags. [S10][S11]


## Estrutura recomendada

Quando há UI nativa em um dos apps, separar sharedLogic de sharedUI evita carregar dependências de UI onde não são necessárias. A documentação recente também recomenda separar entry points de Android do código comum. [S8]


## Regra prática

Compartilhe o que precisa ter o mesmo comportamento. Preserve o nativo onde a experiência, ecossistema ou manutenção local justificarem. A quantidade máxima de código compartilhado não é a métrica de sucesso.


# 4. Arquitetura de referência para o tutorial

Usaremos um app fictício de finanças chamado FinPilot. Ele possui Home com saldo/transações, cache offline e confirmação biométrica de uma transferência. O objetivo é demonstrar uma arquitetura que compartilha regras e dados e deixa integrações específicas atrás de interfaces.


## Camadas

Domain contém modelos e casos de uso sem dependência de framework. Data implementa repositories, rede e banco. Presentation expõe estado. UI pode ser compartilhada com Compose Multiplatform ou nativa. Platform concentra APIs como biometria, Keychain/Keystore e analytics.


## Dependência aponta para dentro

UI depende de presentation; presentation depende de domain; data implementa portas definidas no domínio ou em uma camada de contrato. Isso reduz o raio de impacto de SDKs e simplifica testes.


## Interfaces antes de expect/actual

A documentação Kotlin recomenda preferir construções normais como interfaces/factories quando suficiente e usar expect/actual para funções/propriedades ou casos em que a API realmente é platform-specific. [S17]


## Networking e armazenamento

Ktor Client é multiplataforma e permite engines específicos por target; SQLDelight fornece APIs Kotlin typesafe a partir de SQL e suporta Android/iOS; Koin pode fornecer DI comum. [S13][S14][S15]


# 5. Antes do primeiro prompt: Constituição e mapa do repositório

A melhor hora para ensinar um agente sobre seu projeto é antes de ele gerar dezenas de decisões implícitas.


## CONSTITUTION.md

A constituição contém princípios que raramente mudam: arquitetura, política de testes, acessibilidade, segurança, estilo de erro, limites de dependências e definição de pronto. No Spec Kit existe um comando específico para constituição; mesmo sem a ferramenta, o conceito é útil. [S4]


## AGENTS.md curto

Use AGENTS.md como índice operacional: comandos de build, localização da documentação, regras críticas, como executar testes e quando criar ADR. Evite transformar o arquivo em manual gigante. O relato de harness engineering da OpenAI destaca justamente a eficácia de um mapa curto que aponta para docs mais profundos. [S2]


## Documentos por responsabilidade

Mantenha arquitetura, specs, ADRs, runbooks e decisões operacionais em lugares previsíveis. Um agente deve poder responder 'onde encontro a regra?' sem vasculhar 100 mil linhas.


## Contexto local

Quando uma parte do repositório possui regras específicas, prefira instruções locais próximas ao código. A ideia se alinha a custom instructions/path-specific instructions e perfis de agentes em ferramentas atuais. [S19]


# 6. Como escrever uma especificação que um agente consiga executar

Uma spec não deve prescrever cada linha de implementação; deve definir comportamento, fronteiras, estados, restrições e evidências de sucesso.


## Comece pelo resultado

Escreva o problema do usuário, o resultado esperado e o que está fora de escopo. Isso evita que o agente tente 'melhorar' partes adjacentes.


## Use cenários observáveis

Given/When/Then continua útil porque separa contexto, ação e resultado. Thoughtworks destaca clareza, determinismo e linguagem do domínio como características valiosas em SDD. [S6]


## Inclua não-funcionais

Latência, offline, privacidade, compatibilidade, telemetria e acessibilidade são comportamento também. Se só aparecem na revisão, já chegaram tarde.


## Defina evidência

Para cada critério, diga como provar: teste unitário, teste de integração, screenshot, métrica, log, contract test ou execução em target real.


## Evite ambiguidade técnica prematura

A spec diz 'cache válido é exibido sem bloquear a tela'; o plano pode escolher SQLDelight. Separar o quê do como permite revisar produto e arquitetura de forma independente.


# 7. ADRs: decisão arquitetural que não evapora

Um ADR é um registro curto de uma escolha significativa. Para agentes, ele funciona como memória arquitetural: impede que a mesma decisão seja redescoberta em cada feature.


## Quando criar

Crie ADR para escolhas caras de reverter: estratégia de compartilhamento KMP, banco, navegação, isolamento de plataforma, integração iOS, política offline, autenticação e boundaries entre módulos.


## Formato mínimo

Contexto -> forças -> opções -> decisão -> consequências -> status. Não escreva um ensaio; registre o suficiente para evitar a repetição do debate.


## Exemplo

No FinPilot, o ADR-003 decide que a Home é offline-first: cache é exibido imediatamente quando válido, atualização remota ocorre em paralelo e erro de refresh não apaga o conteúdo existente.


## Use consequência como teste de arquitetura

Se o ADR diz que commonMain não depende de SDK Android, um architecture check pode procurar imports proibidos. Quando uma decisão pode ser automatizada, ela deixa de ser mera documentação e vira guardrail.


# 8. De spec para plano técnico

O plano traduz comportamento em desenho de implementação. É aqui que você escolhe módulos, dependências, contratos e estratégia de rollout.


## Mapeie superfícies afetadas

Liste commonMain, androidMain, iosMain, UI, DB, API, analytics, CI e documentação. Se uma mudança toca tudo, talvez a spec esteja grande demais.


## Desenhe contratos antes de classes

Defina interfaces e dados que cruzam boundaries: TransactionRepository, BiometricAuthorizer, Clock, Analytics. Isso ajuda o agente a trabalhar por fatias e facilita fakes.


## Registre opções descartadas

Se duas soluções parecem plausíveis, crie um ADR ou uma seção de alternativas no plano. O objetivo é tornar a escolha revisável antes do código.


## Planeje rollout

Feature flag, migração de schema, compatibilidade de API e observabilidade devem nascer no plano quando pertinentes. Cash App relatou adoção gradual e uso de feature flag em sua trajetória com KMP, um bom lembrete de que rollout faz parte da arquitetura. [S11]


# 9. Tarefas pequenas, verificáveis e delegáveis

Um plano bom ainda é grande demais para execução direta. Tarefas transformam o plano em unidades que um agente consegue concluir sem perder o objetivo.


## Tamanho

Uma boa tarefa costuma produzir um diff compreensível e ter um único critério principal de conclusão. OpenAI relata melhores resultados com tarefas bem delimitadas e ambiente confiável. [S20]


## Dependências

Expresse ordem: contrato antes da implementação, schema antes do repository, fake antes de testar use case, target-specific adapter antes do teste de integração de plataforma.


## Cada tarefa termina com verificação

Não use 'implementar repository'. Use 'implementar TransactionRepository com cache e executar testes X/Y; nenhum import de plataforma em commonMain'.


## Pare quando a spec mudar

Se a execução descobrir um requisito novo, volte à spec/plano. Não deixe o agente transformar uma descoberta em decisão silenciosa.


# 10. Agentes especializados e orquestração

Separar papéis melhora independência. O mesmo modelo pode assumir papéis diferentes; o valor está em separar objetivos e contexto, não necessariamente em usar fornecedores diferentes.


## Research agent

Pesquisa documentação, compatibilidade de versões, APIs e casos de produção. Não altera código.


## Architecture agent

Compara opções contra constituição e ADRs, propõe plano e riscos.


## Implementation agent

Executa tarefas aprovadas e não redefine requisitos.


## Test/evaluator agent

Recebe spec + diff + comandos e tenta demonstrar divergência. O padrão evaluator-optimizer é explicitamente discutido pela Anthropic. [S1]


## Security agent

Procura permissões excessivas, uso de segredos, armazenamento inseguro e superfícies específicas de plataforma.


## Orchestrator

Decide sequência, coleta artefatos e pede decisão humana quando há conflito ou risco alto. Em coding tasks complexas, orchestrator-workers é um padrão adequado porque múltiplos arquivos/subtarefas podem ser delegados. [S1]


# 11. O harness de conformidade

O harness transforma política em software executável. Ele é a diferença entre 'o agente deve seguir arquitetura' e 'o build falha se a arquitetura for violada'.


## Checks rápidos primeiro

Formato, lint e compilação devem falhar em minutos ou segundos. Quanto mais perto da origem, menor o retrabalho.


## Testes comuns e por plataforma

KMP permite commonTest para comportamento compartilhado, mas a própria documentação recomenda testar targets específicos, porque física de UI, APIs e integrações diferem. [S16]


## Arquitetura

Checks podem proibir dependências inversas, imports Android em commonMain, SDKs de UI dentro do domain e referências diretas ao banco em presentation.


## Segurança

Adicione scanning de segredo, dependências, permissões e políticas para comandos de alto risco. A governança de coding agents deve combinar boundaries técnicos e telemetria. [S3]


## Spec verification

Um evaluator deve comparar critérios de aceite com testes/evidências. Nem todo critério vira teste automatizado; nesse caso, evidence.md registra a prova e a revisão humana.


# 12. Networking KMP com Ktor

A camada de rede é um excelente candidato a compartilhamento porque contratos, serialização, retries e mapeamento de erros precisam ser consistentes entre Android e iOS.


## Engine específico, configuração comum

Ktor Client é multiplataforma e usa engines adequados a cada target. A documentação mostra OkHttp/Android para Android e Darwin para iOS, mantendo a maior parte da configuração comum. [S13]


## Não vaze DTO para o domínio

RemoteTransactionDto deve ser convertido para Transaction. Isso protege regras internas quando a API muda.


## Erro como modelo

Transforme timeout, HTTP error, parse error e offline em erros de domínio/infraestrutra definidos. A UI não deveria conhecer detalhes do engine.


## Observabilidade

Inclua request id, latency e categoria de erro sem logar dados sensíveis. O mesmo contrato de telemetria pode ser compartilhado.


# 13. Offline-first com SQLDelight

Offline-first não significa 'sempre cache'. Significa que o comportamento em presença e ausência de rede é uma decisão explícita do produto e da arquitetura.


## Fonte de verdade

Para a Home do tutorial, o banco local é a fonte de leitura imediata. O remote atualiza o cache; a UI observa o estado derivado.


## Schema versionado

SQLDelight verifica schema, statements e migrations e gera APIs Kotlin typesafe. Isso torna o banco adequado a commonMain, com drivers por target. [S14]


## Política de staleness

Defina quando cache é válido. Ex.: mostrar imediatamente se age < 15 min; sempre tentar refresh em background; em erro, manter dados e marcar status degradado.


## Concorrência

Evite dois refreshes simultâneos com um mecanismo de deduplicação/mutex. Esse tipo de regra deve estar no use case/repository, não na tela.


## Testes

Teste: cache vazio+offline; cache válido+remote ok; cache válido+remote falha; cache expirado; resposta duplicada; ordem de transações.


# 14. APIs de plataforma: biometria sem contaminar commonMain

Biometria é deliberadamente específica de plataforma. O objetivo não é esconder isso, e sim isolar a diferença atrás de um contrato comum.


## Contrato

commonMain conhece BiometricAuthorizer.authorize(reason): AuthResult. Android e iOS fornecem implementações com suas APIs nativas.


## Interface + DI

Sempre que possível, prefira interface e factory/DI; a documentação Kotlin recomenda isso em relação a usar classes expect/actual indiscriminadamente. [S17]


## expect/actual quando fizer sentido

Você pode usar expect fun provideBiometricAuthorizer() e actual em androidMain/iosMain, especialmente no bootstrap do grafo de dependências.


## Segurança

Não coloque segredo ou credencial biométrica no shared code. O shared recebe apenas o resultado necessário ao caso de uso. A autorização do sistema operacional continua sendo a fonte de confiança.


## Teste

commonTest usa FakeBiometricAuthorizer; Android/iOS têm testes de integração próprios quando possível.


# 15. UI compartilhada ou nativa? Uma decisão, não uma religião

Compose Multiplatform permite compartilhar UI, mas KMP também funciona muito bem com UIs nativas. A escolha deve ser feita tela a tela ou produto a produto.


## UI compartilhada

Boa quando o design system e o fluxo devem permanecer alinhados, o time é Kotlin-heavy e a consistência entre plataformas vale mais que divergências locais.


## UI nativa

Boa quando o produto explora profundamente APIs/idiomas de plataforma, equipes são especializadas ou a organização já possui bases SwiftUI/Compose fortes.


## Meio-termo

Compartilhe ViewModel/state e implemente Android Compose + iOS SwiftUI. A documentação KMP trata esse nível como opção de primeira classe. [S9]


## Registre no ADR

A decisão afeta dependências, testes, contratação, ownership e design system. Portanto, merece rastreabilidade.


# 16. Tutorial prático - feature 001: Home offline-first

Agora vamos atravessar o workflow completo, do requisito ao código e à evidência. Os arquivos correspondentes estão no repositório entregue junto com este PDF.


## Passo 1 - escreva a intenção

Feature: 'Ao abrir a Home, o usuário vê o último saldo e transações disponíveis imediatamente; o app atualiza em background e não apaga conteúdo quando a rede falha'.


## Passo 2 - crie a spec

Em specs/001-offline-home/spec.md, descreva cenários de cache, refresh, falha e staleness. Defina p95 de render do cache, sem inventar promessa impossível: o número deve vir da meta do produto.


## Passo 3 - ADR

ADR-003 define banco local como fonte imediata de leitura e remote como atualizador. Também registra que erro de refresh é estado degradado, não estado vazio.


## Passo 4 - plano

Mapeie SQLDelight schema, TransactionRepository, HomeUseCase, HomeState, Ktor endpoint e testes.


## Passo 5 - tarefas

Crie tarefas independentes: schema; remote data source; repository; use case; state holder; tests; telemetry; docs.


## Passo 6 - implementação

O agente executa uma tarefa por vez e roda scripts/verify.sh antes de concluir.


## Passo 7 - evaluator

Outro agente lê spec + diff + evidence.md e tenta demonstrar que um critério ficou sem prova.


## Passo 8 - PR

A descrição do PR referencia spec e ADR, lista evidências e riscos remanescentes.


# 17. Tutorial prático - feature 002: transferência com biometria

A segunda feature mostra por que boundaries de plataforma precisam nascer no desenho, e não como remendo depois que commonMain já conhece Android/iOS.


## Requisito

Transferências acima de um limite configurável exigem autorização biométrica quando disponível. Em dispositivo sem biometria elegível, a UI deve seguir a política de fallback definida pelo produto.


## Spec

Defina estados: notRequired, promptShown, approved, rejected, unavailable, cancelled. Não trate todos como Boolean.


## Plano

TransferUseCase consulta policy, chama BiometricAuthorizer quando necessário e só então chama TransferRepository. Android/iOS implementam o authorizer.


## Segurança

O agente não pode criar fallback 'silencioso' para aprovar quando biometria falha. Essa regra entra na constituição e em testes.


## Evidência

commonTest cobre policy; testes de adapters cobrem mapping de APIs; evidence.md registra teste manual em simulator/device quando API real não for automatizável.


# 18. Código de referência KMP

Os trechos abaixo mostram a intenção arquitetural. O repositório entregue contém versões separadas por source set.


## Repository contract

interface TransactionRepository {
    fun observeHome(): Flow<HomeSnapshot>
    suspend fun refresh(): RefreshResult
}

class LoadHomeUseCase(
    private val repository: TransactionRepository
) {
    operator fun invoke(): Flow<HomeSnapshot> = repository.observeHome()
    suspend fun refresh() = repository.refresh()
}


## Biometria

interface BiometricAuthorizer {
    suspend fun authorize(reason: String): AuthResult
}

sealed interface AuthResult {
    data object Approved : AuthResult
    data object Rejected : AuthResult
    data object Cancelled : AuthResult
    data object Unavailable : AuthResult
}


## Factory por plataforma

// commonMain
expect fun platformBiometricAuthorizer(): BiometricAuthorizer

// androidMain
actual fun platformBiometricAuthorizer(): BiometricAuthorizer =
    AndroidBiometricAuthorizer(/* platform dependencies */)

// iosMain
actual fun platformBiometricAuthorizer(): BiometricAuthorizer =
    IosBiometricAuthorizer(/* platform dependencies */)


# 19. Testes: o evaluator que não depende de opinião

Testes são a principal linguagem de evidência do coding agent. Eles não substituem revisão, mas reduzem radicalmente o espaço para interpretações convenientes.


## commonTest

Teste regras, reducers, use cases, mappers e repository com fakes multiplataforma. A documentação Kotlin recomenda kotlin.test no commonTest. [S16]


## Target-specific

Teste adapters que dependem de Android/iOS nos source sets correspondentes. Não conclua que um teste JVM prova uma integração Kotlin/Native.


## Contract tests

O mesmo conjunto de casos pode ser aplicado a implementações diferentes de repository para provar semântica equivalente.


## Testes de arquitetura

Valide boundaries do código com scripts simples ou ferramentas específicas. Ex.: commonMain não pode importar android.* ou platform.Foundation fora de adapters autorizados.


## Adversarial review

Peça ao evaluator para gerar contraexemplos a partir da spec e executar os testes que melhor os aproximam.


# 20. GitHub Actions como parte do harness

CI é o árbitro que não esquece regras. O repositório exemplo inclui um workflow base com jobs separados para verificações rápidas e targets que exigem macOS.


## Linux job

Executa format/lint, common tests e build Android. É barato e rápido.


## macOS job

Executa tarefas relevantes para iOS/Kotlin Native. iOS exige toolchain Apple; por isso um runner macOS é parte real do custo de KMP.


## Artifacts

Relatórios de teste e evidence gerados podem ser anexados ao workflow. Um coding agent deve conseguir apontar para a execução que prova o resultado.


## Branch protection

Em um repositório real, configure checks obrigatórios e revisão antes de merge. Autonomia de agente só é confiável se ela não puder ignorar o próprio harness.


# 21. Segurança operacional dos coding agents

Coding agents executam comandos e podem acessar recursos. Isso transforma segurança de desenvolvimento em um problema de autorização e observabilidade, não apenas de qualidade de código.


## Menor privilégio

Dê acesso apenas ao que a tarefa exige. Leitura do repo não implica acesso a produção.


## Network policy

Restringir e observar acesso de rede reduz risco de exfiltração e dependências inesperadas. A OpenAI descreve políticas de rede e execução confinada como parte do uso seguro de Codex. [S3]


## Segredos

Use secret stores/CI secrets; não cole tokens em specs, prompts ou AGENTS.md. Logs devem redigir valores sensíveis.


## Aprovação humana

Mudanças destrutivas, deploy, migração irreversível e alteração de autorização pedem confirmação explícita.


## Telemetria

Guarde logs de comandos, resultados de testes e contexto de decisão suficiente para auditoria, respeitando privacidade.


# 22. Feedback de produção volta para a spec

O workflow não termina no merge. Uma metodologia realmente útil aprende com métricas, incidentes e feedback do usuário.


## Métricas como critério

Se a spec prometeu render de cache rápido, monitore isso. Uma promessa não observada é só texto.


## Incidente vira mudança de conhecimento

Um bug recorrente deve gerar teste, regra, doc ou ferramenta. O relato de harness engineering descreve justamente devolver lacunas encontradas pelo agente ao repositório. [S2]


## Tech debt explícita

Quando uma solução provisória é aceita, registre a dívida, consequência e gatilho para revisitá-la.


## Converge

O GitHub Spec Kit atual inclui um estágio de convergência no fluxo agentic SDD. Independentemente da ferramenta, a ideia de reconciliar artifacts e implementação depois da execução é valiosa. [S4]


# 23. Como usar GitHub Spec Kit sem terceirizar o pensamento

Spec Kit é um acelerador de processo, não um substituto de decisão. Ele é particularmente útil quando você quer comandos previsíveis e artefatos padronizados para diferentes agentes.


## Instalação

A documentação atual indica instalação do Specify CLI e inicialização do projeto com uma integração de coding agent. Verifique a versão vigente antes de instalar, porque o projeto evolui rapidamente. [S4]


## Constituição

Defina princípios do projeto uma vez e revise quando a arquitetura realmente mudar.


## Fluxo

Use specify -> clarify -> plan -> checklist -> tasks -> analyze -> implement nos trabalhos que justificarem. Você não precisa de todas as fases para mudanças triviais; o custo do processo deve acompanhar o risco. [S4]


## Integração com KMP

O Spec Kit não é específico de linguagem. A especificidade KMP vive na constituição, ADRs, templates, comandos de verificação e examples do repo.


## Alternativa manual

Se não quiser instalar ferramenta, a estrutura deste repositório funciona apenas com Markdown + Git + coding agent. A metodologia é mais importante que o CLI.


# 24. Publicando o playbook no GitHub

O objetivo final deste material é que o processo seja clonável, revisável e melhorado como qualquer software.


## 1. Crie o repositório local

git init
git add .
git commit -m &quot;docs: add agentic KMP engineering playbook&quot;


## 2. Crie o repositório remoto

# com GitHub CLI autenticada
gh repo create agentic-kmp-playbook --public --source=. --remote=origin --push


## 3. Configure proteção

No GitHub, torne os jobs principais obrigatórios antes do merge e exija review nas branches protegidas. Para times, adicione CODEOWNERS às áreas de segurança/arquitetura.


## 4. Use Issues como entrada

Escreva a issue em linguagem de produto; o agente transforma a intenção em spec. OpenAI recomenda prompts parecidos com issues/PRs por fornecerem contexto claro e escopo. [S20]


## 5. Versione o playbook

Quando regras do processo mudarem, trate isso como change próprio. O harness também é software e precisa de evolução controlada.


## 6. README como onboarding

README explica objetivo e quickstart; AGENTS.md explica como o agente trabalha; docs/ explicam arquitetura; specs/ contam a história das mudanças.


# 25. Checklist de aplicação em um time real

Você não precisa adotar tudo no primeiro dia. Comece pelo conjunto mínimo que reduz ambiguidade e retrabalho; depois automatize as falhas recorrentes.


## Nível 1 - Fundamentos

AGENTS.md curto, constituição, arquitetura documentada, comandos de build/teste confiáveis.


## Nível 2 - Mudanças

Spec, plano e tasks para features médias/grandes; ADR para decisões caras.


## Nível 3 - Harness

CI, architecture checks, security checks, evidence e PR template.


## Nível 4 - Agentes especializados

Research, implementation e evaluator separados; orquestração explícita.


## Nível 5 - Autonomia

Agente abre PR, responde feedback e corrige CI; merge/deploy conforme risco e políticas.


## Métrica de sucesso

Redução de lead time sem aumento de regressões, rollback ou retrabalho. Número de linhas geradas por IA não é objetivo.


# Referências


- **[S1] Anthropic - Building effective agents** - https://www.anthropic.com/engineering/building-effective-agents - Distingue workflows de agents e recomenda padrões simples e componíveis, incluindo orchestrator-workers e evaluator-optimizer.

- **[S2] OpenAI - Harness engineering: leveraging Codex in an agent-first world** - https://openai.com/index/harness-engineering/ - Relato de engenharia de 2026: conhecimento do repositório como system of record, AGENTS.md como mapa, docs estruturados e harness de avaliação.

- **[S3] OpenAI - Running Codex safely at OpenAI** - https://openai.com/index/running-codex-safely/ - Controles de execução, limites técnicos, políticas de rede, aprovações e telemetria para coding agents.

- **[S4] GitHub Spec Kit - Documentation** - https://github.github.com/spec-kit/ - Fluxo Spec -> Plan -> Tasks -> Implement; integrações com coding agents, extensões, presets, workflows e quality gates.

- **[S5] GitHub Spec Kit - Specification-Driven Development** - https://github.com/github/spec-kit/blob/main/spec-driven.md - Metodologia SDD: especificação como artefato primário, refinamento contínuo, pesquisa e feedback bidirecional.

- **[S6] Thoughtworks - Spec-driven development** - https://www.thoughtworks.com/en-br/insights/blog/agile-engineering-practices/spec-driven-development-unpacking-2025-new-engineering-practices - Discute SDD em prática, clareza/determinismo, Given/When/Then e separação entre planejamento e implementação.

- **[S7] AWS - Kiro Documentation** - https://aws.amazon.com/documentation-overview/kiro/ - Specs, steering files e agent hooks como mecanismos de contexto persistente e automação.

- **[S8] Kotlin - Recommended Kotlin Multiplatform project structure** - https://kotlinlang.org/docs/multiplatform/multiplatform-project-recommended-structure.html - Recomendações atuais para separar shared logic, shared UI e entry points, especialmente quando iOS usa UI nativa.

- **[S9] Kotlin - Multiplatform ViewModel** - https://kotlinlang.org/docs/multiplatform/compose-viewmodel.html - Mostra três níveis de compartilhamento: UI+ViewModel, ViewModel compartilhado com UI nativa, ou apenas repository/data compartilhados.

- **[S10] Kotlin - Real-world KMP use cases** - https://kotlinlang.org/docs/multiplatform/use-cases-examples.html - Casos de produção e estratégias de adoção em empresas como Forbes, McDonald's, Philips, Cash App, Doist e outras.

- **[S11] Kotlin - Cash App case study** - https://kotlinlang.org/case-studies/cash-app/ - Adoção gradual de KMP, shared business/native UI, rollout controlado e experiência com integração no build iOS.

- **[S12] Kotlin - Cross-platform mobile development** - https://kotlinlang.org/docs/multiplatform/cross-platform-mobile-development.html - KMP como compartilhamento flexível entre Android e iOS, com exemplos de empresas e preservação da experiência nativa.

- **[S13] Ktor - Client engines** - https://ktor.io/docs/client-engines.html - Ktor Client multiplataforma e engines específicos por plataforma, como OkHttp/Android e Darwin.

- **[S14] SQLDelight - Overview** - https://sqldelight.github.io/sqldelight/ - Banco multiplataforma com APIs Kotlin typesafe geradas a partir de SQL e suporte Android/iOS.

- **[S15] Koin - Kotlin Multiplatform Dependency Injection** - https://staging.insert-koin.io/docs/reference/koin-mp/kmp/ - DI multiplataforma com suporte Android, iOS e demais targets.

- **[S16] Kotlin - Test your multiplatform app** - https://kotlinlang.org/docs/multiplatform-run-tests.html - commonTest, testes específicos de plataforma e necessidade de executar em targets reais.

- **[S17] Kotlin - Expected and actual declarations** - https://kotlinlang.org/docs/multiplatform/multiplatform-expect-actual.html - Mecanismo expect/actual e recomendação de preferir interfaces/factories quando possível.

- **[S18] Kotlin - iOS integration methods** - https://kotlinlang.org/docs/multiplatform/multiplatform-ios-integration-overview.html - Integração local/remota do framework KMP no iOS, incluindo SwiftPM, CocoaPods e XCFramework.

- **[S19] GitHub Docs - Custom agents** - https://docs.github.com/pt/copilot/concepts/agents/cloud-agent/about-custom-agents - Agentes especializados definidos por Markdown, ferramentas e servidores MCP.

- **[S20] OpenAI - How OpenAI uses Codex** - https://openai.com/business/guides-and-resources/how-openai-uses-codex/ - Práticas: tarefas bem delimitadas, ambiente de desenvolvimento confiável, prompts como issues, AGENTS.md e iteração.