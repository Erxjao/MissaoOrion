package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** CHEFE FINAL - A entidade que está devorando a galáxia. */
public class RainhaDoVazio extends Inimigo {

    private boolean furiosa = false;

    public RainhaDoVazio() {
        super("RAINHA DO VAZIO", 180, 16, 0, 1000);
    }

    @Override
    public String arteAscii() {
        return """
                           /\\    /\\    /\\
                          /  \\__/  \\__/  \\
                         |   ◣  ★  ◢      |
                         |    \\▼▼▼▼/      |
                       ~~~\\____________/~~~
                      ~~~~~~ VAZIO ~~~~~~~~
                """;
    }

    @Override
    public String fraseDeEntrada() {
        return "\"Estrelas, planetas, civilizações... tudo vira silêncio dentro de mim. Você será o próximo.\"";
    }

    @Override
    protected int chanceEspecial() {
        return furiosa ? 50 : 35;
    }

    @Override
    public void agir(Nave alvo, Random random, Tela tela) {
        if (!furiosa && casco <= cascoMax / 2) {
            furiosa = true;
            tela.linha(Tela.NEGRITO + Tela.VERMELHO, "\n  ☄️  A RAINHA DO VAZIO ENTRA EM FÚRIA! Seus olhos ficam vermelhos!");
        }
        super.agir(alvo, random, tela);
    }

    @Override
    protected void ataqueBasico(Nave alvo, Random random, Tela tela) {
        int bonus = furiosa ? 5 : 0;
        tela.linha(Tela.VERMELHO, "  💥 A Rainha chicoteia sua nave com tentáculos de antimatéria!");
        alvo.receberDano(dano + bonus + random.nextInt(5), tela);
    }

    @Override
    protected void habilidadeEspecial(Nave alvo, Random random, Tela tela) {
        int golpe = random.nextInt(3);
        if (golpe == 0) {
            tela.linha(Tela.AMARELO, "  🕳️  A Rainha abre um BURACO NEGRO em miniatura!");
            alvo.receberDano(28 + random.nextInt(6), tela);
        } else if (golpe == 1) {
            int curado = curar(18);
            tela.linha(Tela.AMARELO, "  🌑 A Rainha absorve uma estrela próxima e REGENERA " + curado + " de casco!");
        } else {
            tela.linha(Tela.AMARELO, "  📢 GRITO DO VAZIO! Seus sistemas falham!");
            alvo.drenarEnergia(20);
            alvo.desligarEscudo();
            tela.linha(Tela.AMARELO, "  🔌 -20 de energia e escudo desativado.");
        }
    }

    /** O chefe tem firewall: 50% de chance de resistir ao hack. */
    @Override
    public boolean hackear(int turnos, Random random) {
        if (random.nextBoolean()) {
            return false;
        }
        return super.hackear(1, random);
    }

    @Override
    public boolean isChefe() {
        return true;
    }
}
