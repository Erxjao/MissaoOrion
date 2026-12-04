package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Setor 1 - Verme gigante que vive dentro dos asteroides e come metal. */
public class VermeEspacial extends Inimigo {

    public VermeEspacial() {
        super("Verme Devorador de Asteroides", 45, 8, 40, 120);
    }

    @Override
    public String arteAscii() {
        return """
                    __/\\__/\\__/\\__
                   <  @  )  )  )  )====>
                    ‾‾\\/‾‾\\/‾‾\\/‾‾
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "*Um ronco grave faz tremer o casco... algo saiu de dentro de uma rocha!*";
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        tela.linha(Tela.AMARELO, "  🐛 " + nome + " dá uma MORDIDA CORROSIVA e suga sua energia!");
        alvo.drenarEnergia(12);
        tela.linha(Tela.AMARELO, "  ⚡ Você perdeu 12 de energia.");
        alvo.receberDano(dano - 2, tela);
    }
}
