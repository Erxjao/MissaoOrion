package br.com.missaoorion.estrategia;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/** Estratégia concreta: defensiva. Cria um escudo e contra-ataca de leve. */
public class EscudoDefletor implements EstrategiaDeCombate {

    @Override
    public String nome() { return "Escudo Defletor"; }

    @Override
    public String descricao() { return "Gera escudo de 22-30 pontos e reflete um pouco de dano."; }

    @Override
    public String icone() { return "🛡️"; }

    @Override
    public int custoEnergia() { return 10; }

    @Override
    public void executar(Nave nave, Inimigo alvo, Random random, Tela tela) {
        int escudo = 22 + random.nextInt(9);
        nave.adicionarEscudo(escudo);
        int reflexo = alvo.receberDano(4 + random.nextInt(4));
        tela.linha(Tela.AZUL, "  🛡️  Escudo ativado: +" + escudo + " de proteção!");
        tela.linha(Tela.AZUL, "     A onda do escudo ricocheteia e causa " + reflexo + " de dano no inimigo.");
    }
}
