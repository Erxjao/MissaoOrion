package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Setor 2 - Mercenário frio e preciso. */
public class CacadorDeRecompensas extends Inimigo {

    public CacadorDeRecompensas() {
        super("Caçador de Recompensas K-9", 55, 13, 70, 200);
    }

    @Override
    public String arteAscii() {
        return """
                      ___
                   __/ ◉ \\__
                  [__|===|__]=====-
                     \\___/
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "\"Sua cabeça vale 10 mil créditos. Nada pessoal, piloto.\"";
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        tela.linha(Tela.AMARELO, "  🎯 " + nome + " mira com calma... TIRO CALIBRADO!");
        alvo.receberDano(dano * 2, tela);
    }
}
