package br.com.missaoorion.fabrica;

import br.com.missaoorion.modelo.inimigos.CacadorDeRecompensas;
import br.com.missaoorion.modelo.inimigos.CorvetaPirata;
import br.com.missaoorion.modelo.inimigos.Inimigo;

import java.util.Random;

/** Criador concreto do Setor 2. */
public class FabricaTerritorioPirata extends FabricaDeInimigos {

    public FabricaTerritorioPirata(Random random) {
        super(random);
    }

    @Override
    protected Inimigo criarInimigo() {
        return random.nextBoolean() ? new CorvetaPirata() : new CacadorDeRecompensas();
    }

    @Override
    public String nomeDoSetor() {
        return "SETOR 2 — Território Pirata de Tortuga-9";
    }

    @Override
    public String descricaoDoSetor() {
        return "Uma estação clandestina onde sucata, contrabando e confusão são a moeda local.";
    }
}
