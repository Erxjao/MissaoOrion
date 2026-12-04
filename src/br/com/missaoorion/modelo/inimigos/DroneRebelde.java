package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Setor 1 - Drone de mineração que ganhou consciência (e mau humor). */
public class DroneRebelde extends Inimigo {

    public DroneRebelde() {
        super("Drone Minerador Rebelde", 38, 7, 35, 100);
    }

    @Override
    public String arteAscii() {
        return """
                      .-=-.
                    _(o_o)_
                   /_|___|_\\
                     /   \\
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "\"BIP-BOP. MINERAÇÃO CANCELADA. NOVO OBJETIVO: TRITURAR NAVE.\"";
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        int curado = curar(10);
        tela.linha(Tela.AMARELO, "  🔧 " + nome + " ativa o AUTORREPARO e recupera " + curado + " de casco!");
    }
}
