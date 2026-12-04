package br.com.missaoorion.estrategia;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Estratégia concreta: libera nanobots que consertam o casco. */
public class ReparoNanobots implements EstrategiaDeCombate {

    @Override
    public String nome() { return "Reparo com Nanobots"; }

    @Override
    public String descricao() { return "Recupera 25-37 de casco."; }

    @Override
    public String icone() { return "🔧"; }

    @Override
    public int custoEnergia() { return 20; }

    @Override
    public void executar(Nave nave, Inimigo alvo, Random random, Tela tela) {
        int reparado = nave.reparar(25 + random.nextInt(13));
        tela.linha(Tela.VERDE, "  🔧 Nanobots em ação! Seu casco recuperou " + reparado + " pontos.");
    }
}
