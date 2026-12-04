package br.com.missaoorion.ui;

import java.nio.charset.StandardCharsets;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Responsável por TODA a interação com o terminal (entrada e saída).
 * GRASP - Alta Coesão: nenhuma outra classe usa Scanner ou formata cores.
 *
 * Dica: se as cores aparecerem como códigos estranhos no seu terminal,
 * rode com a opção de VM  -DsemCores=true
 * Para desligar o efeito de "digitação":  -DsemAnimacao=true
 */
public final class Tela {

    public static final String RESET = "\u001B[0m";
    public static final String NEGRITO = "\u001B[1m";
    public static final String VERMELHO = "\u001B[31m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARELO = "\u001B[33m";
    public static final String AZUL = "\u001B[34m";
    public static final String ROXO = "\u001B[35m";
    public static final String CIANO = "\u001B[36m";

    private static final boolean CORES = !Boolean.getBoolean("semCores");
    private static final boolean ANIMACAO = !Boolean.getBoolean("semAnimacao");

    private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

    public String cor(String cor, String texto) {
        return CORES ? cor + texto + RESET : texto;
    }

    public void linha() {
        System.out.println();
    }

    public void linha(String texto) {
        System.out.println(texto);
    }

    public void linha(String cor, String texto) {
        System.out.println(cor(cor, texto));
    }

    /** Escreve o texto letra por letra, como um computador de bordo. */
    public void narrar(String texto) {
        if (!ANIMACAO) {
            System.out.println(texto);
            return;
        }
        for (char c : texto.toCharArray()) {
            System.out.print(c);
            System.out.flush();
            dormir(12);
        }
        System.out.println();
    }

    public void separador() {
        linha(CIANO, "═".repeat(66));
    }

    public void titulo(String texto) {
        linha();
        separador();
        linha(NEGRITO + AMARELO, "  " + texto);
        separador();
    }

    /** Monta uma barra visual, ex: ██████░░░░ */
    public String barra(int atual, int maximo, int tamanho, String cor) {
        int cheios = maximo <= 0 ? 0 : (int) Math.round((double) Math.max(0, atual) / maximo * tamanho);
        cheios = Math.min(tamanho, cheios);
        return cor(cor, "█".repeat(cheios)) + "░".repeat(tamanho - cheios);
    }

    public String lerTexto(String prompt) {
        System.out.print(cor(VERDE, prompt));
        return lerLinha().trim();
    }

    /** Lê um número validado entre min e max (nunca quebra com letras). */
    public int lerOpcao(String prompt, int min, int max) {
        while (true) {
            System.out.print(cor(VERDE, prompt));
            String entrada = lerLinha().trim();
            try {
                int valor = Integer.parseInt(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException ignorada) {
                // cai na mensagem abaixo
            }
            linha(VERMELHO, "  ⚠ Opção inválida! Digite um número entre " + min + " e " + max + ".");
        }
    }

    public void pausar() {
        System.out.print(cor(ROXO, "\n  [Pressione ENTER para continuar...]"));
        lerLinha();
    }

    public void dormir(int ms) {
        if (!ANIMACAO) {
            return;
        }
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private String lerLinha() {
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException e) {
            linha(VERMELHO, "\nTransmissão encerrada. Até a próxima, piloto!");
            System.exit(0);
            return "";
        }
    }
}
