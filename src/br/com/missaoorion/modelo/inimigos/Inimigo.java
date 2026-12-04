package br.com.missaoorion.modelo.inimigos;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/**
 * Classe base de todos os inimigos.
 *
 * ╔══════════════════════════════════════════════════════════════╗
 * ║ PADRÃO FACTORY METHOD  →  este é o PRODUTO abstrato          ║
 * ╚══════════════════════════════════════════════════════════════╝
 * O jogo (Batalha) só conhece "Inimigo". Quem decide QUAL inimigo
 * concreto será criado são as fábricas do pacote "fabrica".
 */
public abstract class Inimigo {

    protected final String nome;
    protected int casco;
    protected final int cascoMax;
    protected final int dano;
    private final int recompensa;
    private final int pontos;
    private int turnosHackeado;

    protected Inimigo(String nome, int cascoMax, int dano, int recompensa, int pontos) {
        this.nome = nome;
        this.cascoMax = cascoMax;
        this.casco = cascoMax;
        this.dano = dano;
        this.recompensa = recompensa;
        this.pontos = pontos;
    }

    /** Desenho ASCII exibido quando o inimigo aparece. */
    public abstract String arteAscii();

    /** Frase de efeito do inimigo ao surgir. */
    public abstract String fraseDeEntrada();

    /** Golpe especial único de cada inimigo. */
    protected abstract void habilidadeEspecial(Nave alvo, Random random, Tela tela);

    /** Chance (0-100) de usar o golpe especial no turno. */
    protected int chanceEspecial() {
        return 30;
    }

    /** Turno do inimigo. */
    public void agir(Nave alvo, Random random, Tela tela) {
        if (turnosHackeado > 0) {
            turnosHackeado--;
            tela.linha(Tela.ROXO, "  💻 Os sistemas de " + nome + " estão hackeados! Ele fica à deriva neste turno.");
            return;
        }
        if (random.nextInt(100) < chanceEspecial()) {
            habilidadeEspecial(alvo, random, tela);
        } else {
            ataqueBasico(alvo, random, tela);
        }
    }

    protected void ataqueBasico(Nave alvo, Random random, Tela tela) {
        int danoCausado = dano + random.nextInt(5);
        tela.linha(Tela.VERMELHO, "  💥 " + nome + " dispara contra você!");
        alvo.receberDano(danoCausado, tela);
    }

    public int receberDano(int quantidade) {
        int antes = casco;
        casco = Math.max(0, casco - quantidade);
        return antes - casco;
    }

    protected int curar(int quantidade) {
        int antes = casco;
        casco = Math.min(cascoMax, casco + quantidade);
        return casco - antes;
    }

    /** Tenta hackear o inimigo. Retorna true se o hack funcionou. */
    public boolean hackear(int turnos, Random random) {
        turnosHackeado = Math.max(turnosHackeado, turnos);
        return true;
    }

    public boolean estaHackeado() {
        return turnosHackeado > 0;
    }

    public boolean estaDestruido() {
        return casco <= 0;
    }

    public boolean isChefe() {
        return false;
    }

    public void mostrarPainel(Tela tela) {
        String status = estaHackeado() ? tela.cor(Tela.ROXO, "  [HACKEADO]") : "";
        tela.linha(Tela.NEGRITO + Tela.VERMELHO, "  👾 " + nome + status);
        tela.linha("     Casco   " + tela.barra(casco, cascoMax, 20, Tela.VERMELHO) + "  " + casco + "/" + cascoMax);
    }

    public String getNome() { return nome; }
    public int getCasco() { return casco; }
    public int getCascoMax() { return cascoMax; }
    public int getRecompensa() { return recompensa; }
    public int getPontos() { return pontos; }
}
