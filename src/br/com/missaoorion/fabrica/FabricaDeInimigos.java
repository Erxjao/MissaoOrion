package br.com.missaoorion.fabrica;

import br.com.missaoorion.modelo.inimigos.Inimigo;

import java.util.Random;

/**
 * ╔══════════════════════════════════════════════════════════════╗
 * ║ PADRÃO FACTORY METHOD (Criacional - GoF)                     ║
 * ║ Esta é a classe CRIADORA abstrata (Creator).                 ║
 * ╚══════════════════════════════════════════════════════════════╝
 *
 * Problema que resolve: no código "bola de lama" do pdDragon, os
 * monstros eram criados com vários if/else (if andar == 1 ... else if).
 * Cada novo monstro exigia mexer nesse bloco gigante.
 *
 * Solução: cada SETOR da galáxia tem a sua própria fábrica (subclasse),
 * que sobrescreve o método-fábrica criarInimigo(). O jogo pede um inimigo
 * chamando spawnar() e NÃO sabe qual classe concreta está sendo instanciada.
 *
 * Para criar um setor novo: basta criar outra subclasse. Nada mais muda.
 * (Princípio Aberto/Fechado - aberto para extensão, fechado para modificação.)
 */
public abstract class FabricaDeInimigos {

    protected final Random random;

    protected FabricaDeInimigos(Random random) {
        this.random = random;
    }

    /** O FACTORY METHOD: cada subclasse decide qual Inimigo concreto criar. */
    protected abstract Inimigo criarInimigo();

    public abstract String nomeDoSetor();

    public abstract String descricaoDoSetor();

    /** Indica se é o setor final (do chefe). */
    public boolean setorFinal() {
        return false;
    }

    /**
     * Operação do criador que USA o factory method.
     * Aqui poderiam entrar regras comuns a todos os setores (log, dificuldade...).
     */
    public Inimigo spawnar() {
        Inimigo inimigo = criarInimigo();
        if (inimigo == null) {
            throw new IllegalStateException("A fábrica " + getClass().getSimpleName() + " não criou um inimigo!");
        }
        return inimigo;
    }
}
