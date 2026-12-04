package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Setor 2 - Piratas espaciais que adoram créditos alheios. */
public class CorvetaPirata extends Inimigo {

    public CorvetaPirata() {
        super("Corveta Pirata 'Barba Cósmica'", 62, 11, 60, 180);
    }

    @Override
    public String arteAscii() {
        return """
                        |>
                     ___|___
                  __/  ☠    \\___
                 <==============>
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "\"Arrr! Entregue seus créditos ou vire poeira estelar, marujo!\"";
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        tela.linha(Tela.AMARELO, "  🏴‍☠️ " + nome + " lança um gancho de ABORDAGEM!");
        int roubado = alvo.perderCreditos(15 + random.nextInt(11));
        tela.linha(Tela.AMARELO, "  💸 Os piratas roubaram " + roubado + " créditos!");
        alvo.receberDano(dano / 2, tela);
    }
}
