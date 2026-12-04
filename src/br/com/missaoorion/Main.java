package br.com.missaoorion;

import br.com.missaoorion.jogo.Jogo;

import java.io.FileOutputStream;
import java.io.FileDescriptor;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * MISSÃO ÓRION — RPG espacial de terminal.
 * Projeto da disciplina de Padrões de Projeto.
 *
 * Equipe: Weslly Santos, João Lucas e Lucas Moreira.
 *
 * Padrões GoF aplicados:
 *   1) FACTORY METHOD (Criacional)  → pacote fabrica
 *   2) STRATEGY       (Comportamental) → pacote estrategia (Contexto: modelo.Nave)
 *
 * Para jogar no IntelliJ: clique no ▶ verde ao lado do método main (Shift + F10).
 */
public class Main {
    public static void main(String[] args) {
        // Garante acentos e emojis corretos no console (Windows/JDK 17 usa outro padrão).
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        new Jogo().iniciar();
    }
}
