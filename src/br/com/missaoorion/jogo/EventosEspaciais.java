package br.com.missaoorion.jogo;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/**
 * Eventos aleatórios entre os setores, com escolhas do jogador.
 */
public class EventosEspaciais {

    private final Tela tela;
    private final Random random;

    public EventosEspaciais(Tela tela, Random random) {
        this.tela = tela;
        this.random = random;
    }

    public void sortearEvento(Nave nave) {
        tela.titulo("📡 EVENTO NO HIPERESPAÇO");
        switch (random.nextInt(4)) {
            case 0 -> sinalDeSocorro(nave);
            case 1 -> campoDeAsteroides(nave);
            case 2 -> mercadorMisterioso(nave);
            default -> anomaliaQuantica(nave);
        }
        tela.pausar();
    }

    private void sinalDeSocorro(Nave nave) {
        tela.narrar("  Um sinal de socorro fraco chega pelo rádio: \"...alguém... por favor... cápsula 7...\"");
        tela.linha("   1 - Responder ao chamado");
        tela.linha("   2 - Ignorar e seguir viagem");
        if (tela.lerOpcao("  > ", 1, 2) == 1) {
            if (random.nextInt(100) < 60) {
                tela.linha(Tela.VERDE, "  🙏 Era uma engenheira presa numa cápsula! Agradecida, ela te dá 45 créditos e 1 míssil.");
                nave.ganharCreditos(45);
                nave.adicionarMisseis(1);
                nave.ganharPontos(80);
            } else {
                tela.linha(Tela.VERMELHO, "  ☠️ ERA UMA ARMADILHA! Uma mina explode ao lado da nave!");
                nave.receberDano(15, tela);
            }
        } else {
            tela.linha("  Você desliga o rádio. Às vezes, é melhor não saber.");
        }
    }

    private void campoDeAsteroides(Nave nave) {
        tela.narrar("  ☄️  CAMPO DE ASTEROIDES À FRENTE! O piloto automático falhou, controle manual!");
        tela.linha("   1 - ⬅️  Desviar pela esquerda");
        tela.linha("   2 - ⬆️  Passar pelo meio");
        tela.linha("   3 - ➡️  Desviar pela direita");
        int escolha = tela.lerOpcao("  > ", 1, 3);
        int rotaSegura = 1 + random.nextInt(3);
        if (escolha == rotaSegura) {
            tela.linha(Tela.VERDE, "  😎 Manobra perfeita! E de quebra você minerou cristais: +30 créditos.");
            nave.ganharCreditos(30);
            nave.ganharPontos(60);
        } else {
            int dano = 10 + random.nextInt(11);
            tela.linha(Tela.VERMELHO, "  💥 CRASH! Um asteroide raspou na lateral da nave. (A rota segura era a " + rotaSegura + ")");
            nave.receberDano(dano, tela);
        }
    }

    private void mercadorMisterioso(Nave nave) {
        tela.narrar("  👽 Um mercador Zorbiano se aproxima: \"Jogo rápido, terráqueo? Adivinhe meu número de 1 a 5!\"");
        tela.linha("   Aposta: 20 créditos. Se acertar, ganha 70.");
        tela.linha("   1 - Apostar");
        tela.linha("   2 - Recusar educadamente");
        if (tela.lerOpcao("  > ", 1, 2) == 1) {
            if (!nave.gastarCreditos(20)) {
                tela.linha("  O mercador ri: \"Sem créditos? Volte quando for rico!\"");
                return;
            }
            int palpite = tela.lerOpcao("  Seu palpite (1-5): ", 1, 5);
            int numero = 1 + random.nextInt(5);
            if (palpite == numero) {
                tela.linha(Tela.VERDE, "  🎉 \"Impossível!\" Era " + numero + "! Você ganhou 70 créditos!");
                nave.ganharCreditos(70);
                nave.ganharPontos(100);
            } else {
                tela.linha(Tela.VERMELHO, "  😏 \"Era " + numero + "! Obrigado pelos créditos!\"");
            }
        } else {
            tela.linha("  \"Que pena... seria divertido.\" O mercador some num clarão verde.");
        }
    }

    private void anomaliaQuantica(Nave nave) {
        tela.narrar("  🌀 Uma anomalia quântica brilha à frente. Os sensores não entendem o que é.");
        tela.linha("   1 - Investigar de perto");
        tela.linha("   2 - Contornar com segurança");
        if (tela.lerOpcao("  > ", 1, 2) == 1) {
            int sorte = random.nextInt(3);
            if (sorte == 0) {
                tela.linha(Tela.VERDE, "  🔥 A energia da anomalia turbinou seus canhões! Poder de fogo +4 permanente!");
                nave.aumentarPoderDeFogo(4);
                nave.ganharPontos(100);
            } else if (sorte == 1) {
                tela.linha(Tela.VERDE, "  🧬 A anomalia reforçou a estrutura da nave! Casco máximo +15!");
                nave.aumentarCascoMax(15);
                nave.ganharPontos(100);
            } else {
                tela.linha(Tela.VERMELHO, "  ⚡ A anomalia explode em estática! Você perdeu 20 de energia e levou dano.");
                nave.drenarEnergia(20);
                nave.receberDano(10, tela);
            }
        } else {
            tela.linha("  Prudência também é uma virtude de piloto.");
        }
    }
}
