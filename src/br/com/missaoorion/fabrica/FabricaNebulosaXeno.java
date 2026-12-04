package br.com.missaoorion.fabrica;

import br.com.missaoorion.modelo.inimigos.EnxameXeno;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.modelo.inimigos.MedusaEstelar;

import java.util.Random;

/** Criador concreto do Setor 3. */
public class FabricaNebulosaXeno extends FabricaDeInimigos {

    public FabricaNebulosaXeno(Random random) {
        super(random);
    }

    @Override
    protected Inimigo criarInimigo() {
        return random.nextBoolean() ? new EnxameXeno() : new MedusaEstelar();
    }

    @Override
    public String nomeDoSetor() {
        return "SETOR 3 — Nebulosa Xeno";
    }

    @Override
    public String descricaoDoSetor() {
        return "Uma nuvem roxa e viva. Os sensores captam batimentos cardíacos... vindos do próprio gás.";
    }
}
