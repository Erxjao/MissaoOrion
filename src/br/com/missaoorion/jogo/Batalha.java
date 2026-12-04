package br.com.missaoorion.jogo;

import br.com.missaoorion.estrategia.CanhaoLaser;
import br.com.missaoorion.estrategia.EscudoDefletor;
import br.com.missaoorion.estrategia.EstrategiaDeCombate;
import br.com.missaoorion.estrategia.InvasaoHacker;
import br.com.missaoorion.estrategia.ReparoNanobots;
import br.com.missaoorion.estrategia.SalvaDeMisseis;
import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.List;
import java.util.Random;

/**
 * Controla uma batalha por turnos entre a nave e um inimigo.
 *
 * Repare que NÃO existe switch de ações aqui: o menu é montado a partir
 * da lista "arsenal" (Strategy). Para adicionar um novo ataque, basta
 * criar a classe e incluí-la na lista abaixo.
 */
public class Batalha {

    private final List<EstrategiaDeCombate> arsenal = List.of(
            new CanhaoLaser(),
            new SalvaDeMisseis(),
            new EscudoDefletor(),
            new InvasaoHacker(),
            new ReparoNanobots()
    );

    private final Tela tela;
    private final Random random;

    public Batalha(Tela tela, Random random) {
        this.tela = tela;
        this.random = random;
    }

    public ResultadoBatalha lutar(Nave nave, Inimigo inimigo) {
        apresentarInimigo(inimigo);
        int rodada = 1;

        while (!nave.estaDestruida() && !inimigo.estaDestruido()) {
            tela.linha();
            tela.linha(Tela.CIANO, "────────────────────────── RODADA " + rodada + " ──────────────────────────");
            nave.mostrarPainel(tela);
            tela.linha();
            inimigo.mostrarPainel(tela);
            tela.linha();

            // ─── Turno do jogador ───
            boolean turnoConcluido = false;
            while (!turnoConcluido) {
                int opcao = mostrarMenu(nave, inimigo);
                int opcaoFuga = arsenal.size() + 1;

                if (opcao == opcaoFuga) {
                    if (tentarFugir(nave)) {
                        return ResultadoBatalha.FUGA;
                    }
                    turnoConcluido = true;
                } else {
                    EstrategiaDeCombate escolhida = arsenal.get(opcao - 1);
                    nave.definirEstrategia(escolhida);                         // troca a Strategy
                    turnoConcluido = nave.executarEstrategia(inimigo, random, tela); // delega
                }
            }

            if (inimigo.estaDestruido()) {
                break;
            }

            // ─── Turno do inimigo ───
            tela.dormir(500);
            tela.linha();
            inimigo.agir(nave, random, tela);
            nave.fimDaRodada();
            rodada++;
            tela.dormir(400);
        }

        if (nave.estaDestruida()) {
            return ResultadoBatalha.DERROTA;
        }
        comemorarVitoria(nave, inimigo);
        return ResultadoBatalha.VITORIA;
    }

    private void apresentarInimigo(Inimigo inimigo) {
        tela.linha();
        tela.linha(Tela.VERMELHO, "  🚨 ALERTA DE PROXIMIDADE! 🚨");
        tela.dormir(500);
        tela.linha(Tela.VERMELHO, inimigo.arteAscii());
        tela.narrar("  " + inimigo.getNome() + ": " + inimigo.fraseDeEntrada());
        if (inimigo.isChefe()) {
            tela.linha(Tela.NEGRITO + Tela.ROXO, "\n  ☠️  BATALHA FINAL! Não há como fugir desta vez. ☠️");
        }
        tela.pausar();
    }

    private int mostrarMenu(Nave nave, Inimigo inimigo) {
        tela.linha(Tela.NEGRITO, "  Escolha sua estratégia, piloto:");
        for (int i = 0; i < arsenal.size(); i++) {
            EstrategiaDeCombate e = arsenal.get(i);
            String custo = e.custoEnergia() > 0 ? " [" + e.custoEnergia() + "⚡]" : "";
            String disponivel = e.podeExecutar(nave) ? "" : tela.cor(Tela.VERMELHO, "  (indisponível)");
            tela.linha("   " + (i + 1) + " - " + e.icone() + " " + tela.cor(Tela.AMARELO, e.nome()) + custo
                    + "  — " + e.descricao() + disponivel);
        }
        int opcaoFuga = arsenal.size() + 1;
        if (inimigo.isChefe()) {
            tela.linha("   " + opcaoFuga + " - 🏃 Fugir  " + tela.cor(Tela.VERMELHO, "(impossível contra o chefe!)"));
        } else {
            tela.linha("   " + opcaoFuga + " - 🏃 Tentar fugir (50% de chance, perde créditos)");
        }

        while (true) {
            int opcao = tela.lerOpcao("  > ", 1, opcaoFuga);
            if (opcao == opcaoFuga && inimigo.isChefe()) {
                tela.linha(Tela.VERMELHO, "  A gravidade da Rainha prende sua nave! Lute!");
                continue;
            }
            return opcao;
        }
    }

    private boolean tentarFugir(Nave nave) {
        tela.linha(Tela.AMARELO, "  🏃 Você aciona os propulsores no máximo...");
        tela.dormir(600);
        if (random.nextBoolean()) {
            int perdido = nave.perderCreditos(20);
            tela.linha(Tela.VERDE, "  💨 Fuga bem-sucedida! Na pressa, você derrubou " + perdido + " créditos no espaço.");
            return true;
        }
        tela.linha(Tela.VERMELHO, "  ❌ O inimigo bloqueou sua rota de fuga!");
        return false;
    }

    private void comemorarVitoria(Nave nave, Inimigo inimigo) {
        tela.linha();
        tela.linha(Tela.NEGRITO + Tela.VERDE, "  🎆 BOOOOM! " + inimigo.getNome() + " foi destruído!");
        nave.registrarAbate(inimigo.getPontos());
        if (inimigo.getRecompensa() > 0) {
            nave.ganharCreditos(inimigo.getRecompensa());
            tela.linha(Tela.VERDE, "  💰 Você coletou " + inimigo.getRecompensa() + " créditos dos destroços.");
        }
        tela.linha(Tela.VERDE, "  ⭐ +" + inimigo.getPontos() + " pontos!");
    }
}
