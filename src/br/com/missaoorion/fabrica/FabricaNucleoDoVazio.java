package br.com.missaoorion.fabrica;

import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.modelo.inimigos.RainhaDoVazio;

import java.util.Random;

/** Criador concreto do Setor final: sempre cria o chefe. */
public class FabricaNucleoDoVazio extends FabricaDeInimigos {

    public FabricaNucleoDoVazio(Random random) {
        super(random);
    }

    @Override
    protected Inimigo criarInimigo() {
        return new RainhaDoVazio();
    }

    @Override
    public String nomeDoSetor() {
        return "SETOR FINAL — Núcleo do Vazio";
    }

    @Override
    public String descricaoDoSetor() {
        return "Não há estrelas aqui. Só escuridão... e algo enorme se movendo dentro dela.";
    }

    @Override
    public boolean setorFinal() {
        return true;
    }
}
