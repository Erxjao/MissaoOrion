package br.com.missaoorion.estrategia;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Estratégia concreta: tenta invadir o sistema do inimigo e deixá-lo parado. */
public class InvasaoHacker implements EstrategiaDeCombate {

    @Override
    public String nome() { return "Invasão Hacker"; }

    @Override
    public String descricao() { return "70% de chance de travar o inimigo por 1-2 turnos."; }

    @Override
    public String icone() { return "💻"; }

    @Override
    public int custoEnergia() { return 15; }

    @Override
    public void executar(Nave nave, Inimigo alvo, Random random, Tela tela) {
        tela.linha(Tela.ROXO, "  💻 > sudo invadir --alvo=\"" + alvo.getNome() + "\" --forca-bruta");
        tela.dormir(400);
        boolean conectou = random.nextInt(100) < 70;
        int turnos = 1 + random.nextInt(2);
        if (conectou && alvo.hackear(turnos, random)) {
            tela.linha(Tela.ROXO, "  ✅ ACESSO CONCEDIDO! Os sistemas do inimigo travaram!");
        } else {
            tela.linha(Tela.VERMELHO, "  ⛔ ACESSO NEGADO. O firewall inimigo bloqueou a invasão.");
        }
    }
}
