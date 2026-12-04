# 🚀 MISSÃO ÓRION — RPG Espacial de Terminal

> Projeto da disciplina de **Padrões de Projeto** (Java)
> **Equipe:** Weslly Santos • João Lucas • Lucas Moreira

Ano 3047. A **Rainha do Vazio** está devorando sistemas solares inteiros. Você é o piloto
que carrega o **Núcleo Estelar**, a única arma capaz de detê-la. Atravesse 4 setores hostis,
enfrente alienígenas, piratas e criaturas de plasma, tome decisões em eventos aleatórios,
melhore sua nave na estação espacial e derrote a chefe final.

---

## 🎯 Padrões de Projeto utilizados

| # | Padrão | Categoria GoF | Onde está |
|---|--------|---------------|-----------|
| 1 | **Factory Method** | Criacional | pacote `fabrica` |
| 2 | **Strategy** | Comportamental | pacote `estrategia` + `modelo/Nave.java` (Contexto) |

Também aparecem princípios **GRASP** vistos em aula:
- **Controller** → `jogo/Jogo.java` coordena o fluxo, mas delega o trabalho.
- **Information Expert** → `Nave` altera seus próprios dados (casco, energia, créditos).
- **Alta coesão** → `ui/Tela.java` concentra toda a entrada/saída do terminal.
- **Baixo acoplamento** → o jogo só conhece as abstrações `Inimigo`, `FabricaDeInimigos` e `EstrategiaDeCombate`.

---

### 1) 🏭 Factory Method (Criacional)

**Problema:** no projeto de exemplo (pdDragon), os monstros eram criados com uma sequência de
`if (andar == 1) ... else if (andar == 2) ...`. Cada monstro novo obrigava a mexer nesse bloco.

**Solução:** cada **setor** da galáxia é uma fábrica concreta que sobrescreve o método-fábrica
`criarInimigo()`. O jogo chama `setor.spawnar()` e recebe um `Inimigo`, sem saber qual classe
concreta foi criada.

```
          FabricaDeInimigos  (Creator abstrato)
          + spawnar(): Inimigo          ← usa o factory method
          # criarInimigo(): Inimigo     ← FACTORY METHOD (abstrato)
                     ▲
     ┌───────────────┼─────────────────┬──────────────────────┐
FabricaCinturao   FabricaTerritorio   FabricaNebulosa     FabricaNucleo
Asteroides        Pirata              Xeno                DoVazio
 → DroneRebelde    → CorvetaPirata     → EnxameXeno        → RainhaDoVazio
 → VermeEspacial   → CacadorDeRecomp.  → MedusaEstelar        (chefe)

          Inimigo  (Produto abstrato)  ◄── produtos concretos acima
```

**Trecho principal** (`fabrica/FabricaTerritorioPirata.java`):
```java
@Override
protected Inimigo criarInimigo() {
    return random.nextBoolean() ? new CorvetaPirata() : new CacadorDeRecompensas();
}
```

**Para criar um setor novo:** crie outra subclasse de `FabricaDeInimigos` e adicione na lista
`criarRota()` em `Jogo.java`. Nenhuma outra classe muda (princípio Aberto/Fechado).

---

### 2) ♟️ Strategy (Comportamental)

**Problema:** no pdDragon, as ações de combate ficavam num `switch` gigante
(`case 1: ataque; case 2: magia; case 3: cura...`).

**Solução:** cada ação é uma classe que implementa `EstrategiaDeCombate`. A `Nave` (Contexto)
**tem uma** estratégia e **delega** a execução para ela. A cada turno o jogador troca a estratégia
em tempo de execução. É a mesma ideia do exemplo do **Pato x interface `Voador`** dos slides
("Herança x Composição": prefira composição).

```
  Nave (Contexto)                          <<interface>>
  - estrategia: EstrategiaDeCombate ◆────► EstrategiaDeCombate
  + definirEstrategia(e)                   + executar(nave, alvo, random, tela)
  + executarEstrategia(alvo)               + custoEnergia(), podeExecutar(nave)
                                                    ▲
        ┌──────────────┬──────────────┬─────────────┼──────────────┐
   CanhaoLaser   SalvaDeMisseis  EscudoDefletor  InvasaoHacker  ReparoNanobots
```

**Trecho principal** (`jogo/Batalha.java`):
```java
EstrategiaDeCombate escolhida = arsenal.get(opcao - 1);
nave.definirEstrategia(escolhida);               // troca o comportamento
nave.executarEstrategia(inimigo, random, tela);  // a nave delega
```

**Para criar um ataque novo:** crie uma classe que implemente `EstrategiaDeCombate` e adicione na
lista `arsenal` da `Batalha`. O menu é montado automaticamente, sem `switch`.

---

## 🕹️ Como jogar

1. Digite seu nome, o nome da nave e escolha um modelo:
   - **Caça Estelar Falcão**: muito poder de fogo
   - **Cargueiro Blindado Titã**: casco resistente
   - **Explorador Quântico Órion**: muita energia
2. Em cada setor um inimigo diferente aparece. A cada turno, escolha uma estratégia:
   - 🔫 **Canhão Laser**: grátis, com chance de crítico
   - 🚀 **Salva de Mísseis**: dano alto, gasta munição
   - 🛡️ **Escudo Defletor** (10⚡): absorve o próximo ataque
   - 💻 **Invasão Hacker** (15⚡): trava o inimigo por 1-2 turnos
   - 🔧 **Reparo com Nanobots** (20⚡): recupera o casco
   - 🏃 **Fugir**: 50% de chance (impossível contra a chefe)
3. Entre os setores acontecem **eventos aleatórios** (sinal de socorro, campo de asteroides,
   mercador alienígena, anomalia quântica) com escolhas que mudam sua sorte.
4. Na **Estação Espacial**, gaste créditos com reparos, mísseis e upgrades.
5. Derrote a **Rainha do Vazio** (ela entra em fúria com metade da vida!) e receba sua patente.

---

## 💻 Como abrir e executar no IntelliJ IDEA

1. Extraia o `.zip` e, no IntelliJ, vá em **File → Open** e selecione a pasta `MissaoOrion`.
2. Se pedir, configure o **JDK 17 ou superior** (File → Project Structure → SDK).
3. Abra `src/br/com/missaoorion/Main.java` e clique no ▶ verde (ou `Shift + F10`).
   Também já existe uma configuração de execução pronta chamada **"Missão Órion"**.
4. Jogue pelo console na parte de baixo da tela.

**Dicas:**
- Se as cores aparecerem como códigos estranhos (ex: `[31m`), adicione em
  *Run → Edit Configurations → VM options*: `-DsemCores=true`
- Para tirar o efeito de "digitação" do texto: `-DsemAnimacao=true`

---

## 📁 Estrutura

```
src/br/com/missaoorion/
├── Main.java                  → ponto de entrada
├── jogo/                      → GRASP Controller e fluxo
│   ├── Jogo.java
│   ├── Batalha.java
│   ├── EventosEspaciais.java
│   ├── EstacaoEspacial.java
│   └── ResultadoBatalha.java
├── fabrica/                   → 🏭 FACTORY METHOD
│   ├── FabricaDeInimigos.java       (Creator abstrato)
│   ├── FabricaCinturaoAsteroides.java
│   ├── FabricaTerritorioPirata.java
│   ├── FabricaNebulosaXeno.java
│   └── FabricaNucleoDoVazio.java
├── estrategia/                → ♟️ STRATEGY
│   ├── EstrategiaDeCombate.java     (interface)
│   ├── CanhaoLaser.java
│   ├── SalvaDeMisseis.java
│   ├── EscudoDefletor.java
│   ├── InvasaoHacker.java
│   └── ReparoNanobots.java
├── modelo/
│   ├── Nave.java                    (Contexto do Strategy)
│   ├── ModeloNave.java
│   └── inimigos/                    (Produtos do Factory Method)
│       ├── Inimigo.java
│       ├── DroneRebelde.java, VermeEspacial.java
│       ├── CorvetaPirata.java, CacadorDeRecompensas.java
│       ├── EnxameXeno.java, MedusaEstelar.java
│       └── RainhaDoVazio.java
└── ui/
    └── Tela.java              → entrada/saída do terminal
```
