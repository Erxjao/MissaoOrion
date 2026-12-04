package br.com.missaoorion.estrategia;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║ PADRÃO STRATEGY (Comportamental - GoF)                       ║
 * ║ Esta é a interface da ESTRATÉGIA.                            ║
 * ╚══════════════════════════════════════════════════════════════╝
 *
 * Problema que resolve: no pdDragon original, as ações de combate ficavam
 * num switch gigante (case 1: ataque, case 2: magia, case 3: cura...).
 *
 * Solução: cada ação vira uma classe que implementa esta interface.
 * A Nave (Contexto) guarda uma estratégia e delega a execução para ela.
 * Assim como no exemplo do Pato x interface Voador visto em aula:
 * o comportamento é "plugado" por composição, e pode ser trocado em
 * tempo de execução.
 *
 * Para criar uma nova ação: crie uma classe nova e adicione ao arsenal.
 * Nenhum switch precisa ser alterado.
 */
public interface EstrategiaDeCombate {

    String nome();

    String descricao();

    String icone();

    /** Energia gasta ao executar (0 = grátis). */
    int custoEnergia();

    /** A nave tem recursos para usar esta estratégia? */
    default boolean podeExecutar(Nave nave) {
        return nave.getEnergia() >= custoEnergia();
    }

    default String motivoIndisponivel(Nave nave) {
        return "Energia insuficiente para " + nome() + " (precisa de " + custoEnergia()
                + ", você tem " + nave.getEnergia() + "). Escolha outra ação!";
    }

    /** O comportamento em si. */
    void executar(Nave nave, Inimigo alvo, Random random, Tela tela);
}
