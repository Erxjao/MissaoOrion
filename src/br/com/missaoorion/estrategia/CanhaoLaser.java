package br.com.missaoorion.estrategia;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Estratégia concreta: ataque básico, grátis, com chance de crítico. */
public class CanhaoLaser implements EstrategiaDeCombate {

    @Override
    public String nome() { return "Canhão Laser"; }

    @Override
    public String descricao() { return "Dano baseado no poder de fogo. 15% de chance de CRÍTICO."; }

    @Override
    public String icone() { return "🔫"; }

    @Override
    public int custoEnergia() { return 0; }

    @Override
    public void executar(Nave nave, Inimigo alvo, Random random, Tela tela) {
        int dano = nave.getPoderDeFogo() + random.nextInt(7);
        boolean critico = random.nextInt(100) < 15;
        if (critico) {
            dano *= 2;
            tela.linha(Tela.NEGRITO + Tela.AMARELO, "  ✨ ACERTO CRÍTICO! Você atingiu o ponto fraco!");
        }
        int causado = alvo.receberDano(dano);
        tela.linha(Tela.VERDE, "  🔫 PEW PEW! Seu laser causou " + causado + " de dano em " + alvo.getNome() + "!");
    }
}
