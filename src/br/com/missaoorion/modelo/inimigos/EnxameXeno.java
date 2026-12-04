package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Setor 3 - Uma nuvem de pequenos alienígenas que agem como um só. */
public class EnxameXeno extends Inimigo {

    public EnxameXeno() {
        super("Enxame Xenomórfico", 72, 10, 80, 250);
    }

    @Override
    public String arteAscii() {
        return """
                   •ᴥ•   •ᴥ•    •ᴥ•
                      •ᴥ•   •ᴥ•
                   •ᴥ•  •ᴥ•  •ᴥ•  •ᴥ•
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "*Milhares de olhinhos brilham na escuridão... e chiam ao mesmo tempo.*";
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        tela.linha(Tela.AMARELO, "  🦟 O enxame se divide e ataca por TODOS OS LADOS!");
        for (int i = 1; i <= 3; i++) {
            tela.linha("     Ataque " + i + "...");
            alvo.receberDano(5 + random.nextInt(4), tela);
        }
    }
}
