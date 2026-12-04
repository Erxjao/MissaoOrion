package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Setor 3 - Criatura de plasma que emite pulsos eletromagnéticos. */
public class MedusaEstelar extends Inimigo {

    public MedusaEstelar() {
        super("Medusa Estelar", 80, 12, 85, 260);
    }

    @Override
    public String arteAscii() {
        return """
                     .-""\"""-.
                    (  ◕  ◕   )
                     '-.___.-'
                     ) ( ) ( (
                    ( ) ) ( ) )
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "*Um brilho azul pulsa no vazio... seus painéis começam a piscar.*";
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        tela.linha(Tela.AMARELO, "  ⚡ " + nome + " libera um PULSO EMP!");
        alvo.desligarEscudo();
        alvo.drenarEnergia(15);
        tela.linha(Tela.AMARELO, "  🔌 Seu escudo caiu e você perdeu 15 de energia!");
        alvo.receberDano(dano / 2, tela);
    }
}
