package br.com.missaoorion.estrategia;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Estratégia concreta: alto dano, mas consome munição (mísseis). */
public class SalvaDeMisseis implements EstrategiaDeCombate {

    @Override
    public String nome() { return "Salva de Mísseis"; }

    @Override
    public String descricao() { return "Dano pesado (25-36). Gasta 1 míssil."; }

    @Override
    public String icone() { return "🚀"; }

    @Override
    public int custoEnergia() { return 0; }

    @Override
    public boolean podeExecutar(Nave nave) {
        return nave.getMisseis() > 0;
    }

    @Override
    public String motivoIndisponivel(Nave nave) {
        return "Sem mísseis! Compre mais na Estação Espacial.";
    }

    @Override
    public void executar(Nave nave, Inimigo alvo, Random random, Tela tela) {
        nave.usarMissil();
        int causado = alvo.receberDano(25 + random.nextInt(12));
        tela.linha(Tela.VERDE, "  🚀 FWOOOSH... KABOOM! O míssil causou " + causado + " de dano!");
        tela.linha("     (Mísseis restantes: " + nave.getMisseis() + ")");
    }
}
