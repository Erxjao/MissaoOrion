package br.com.missaoorion.fabrica;

import br.com.missaoorion.modelo.inimigos.DroneRebelde;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.modelo.inimigos.VermeEspacial;

import java.util.Random;

/** Criador concreto do Setor 1. */
public class FabricaCinturaoAsteroides extends FabricaDeInimigos {

    public FabricaCinturaoAsteroides(Random random) {
        super(random);
    }

    @Override
    protected Inimigo criarInimigo() {
        return random.nextBoolean() ? new DroneRebelde() : new VermeEspacial();
    }

    @Override
    public String nomeDoSetor() {
        return "SETOR 1 — Cinturão de Asteroides Kepler";
    }

    @Override
    public String descricaoDoSetor() {
        return "Rochas flutuantes do tamanho de cidades. Antigas minas abandonadas... ou não tão abandonadas.";
    }
}
