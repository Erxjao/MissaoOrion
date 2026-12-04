package br.com.missaoorion.modelo;

import br.com.missaoorion.estrategia.CanhaoLaser;
import br.com.missaoorion.estrategia.EstrategiaDeCombate;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.Random;

/**
 * A nave do jogador.
 *
 * ╔══════════════════════════════════════════════════════════════╗
 * ║ PADRÃO STRATEGY  →  esta classe é o CONTEXTO                 ║
 * ╚══════════════════════════════════════════════════════════════╝
 * A nave NÃO sabe como cada ataque funciona. Ela apenas guarda uma
 * referência para uma EstrategiaDeCombate e DELEGA a execução para ela.
 * Trocar de estratégia em tempo de execução = chamar definirEstrategia().
 * (É a ideia do slide "Herança x Composição": prefira "tem um" a "é um".)
 *
 * GRASP - Information Expert: a nave é quem conhece seu casco, energia,
 * escudo e créditos, então é ela quem altera esses valores.
 */
public class Nave {

    private static final int REGENERACAO_ENERGIA = 6;

    private final String nome;
    private final String piloto;
    private final ModeloNave modelo;

    private int casco;
    private int cascoMax;
    private int energia;
    private final int energiaMax;
    private int poderDeFogo;
    private int misseis;
    private int escudo;
    private int creditos;
    private int pontuacao;
    private int inimigosAbatidos;

    /** Strategy atual (composição). Começa no Canhão Laser. */
    private EstrategiaDeCombate estrategia = new CanhaoLaser();

    public Nave(String nome, String piloto, ModeloNave modelo) {
        this.nome = nome;
        this.piloto = piloto;
        this.modelo = modelo;
        this.cascoMax = modelo.getCasco();
        this.casco = cascoMax;
        this.energiaMax = modelo.getEnergia();
        this.energia = energiaMax;
        this.poderDeFogo = modelo.getPoderDeFogo();
        this.misseis = modelo.getMisseis();
        this.creditos = 50;
    }

    // ───────────────────────── STRATEGY ─────────────────────────

    public void definirEstrategia(EstrategiaDeCombate novaEstrategia) {
        this.estrategia = novaEstrategia;
    }

    public EstrategiaDeCombate getEstrategia() {
        return estrategia;
    }

    /**
     * Executa a estratégia atual. Retorna false se não havia recursos
     * (e então o jogador pode escolher outra coisa sem perder o turno).
     */
    public boolean executarEstrategia(Inimigo alvo, Random random, Tela tela) {
        if (!estrategia.podeExecutar(this)) {
            tela.linha(Tela.VERMELHO, "  ❌ " + estrategia.motivoIndisponivel(this));
            return false;
        }
        energia -= estrategia.custoEnergia();
        estrategia.executar(this, alvo, random, tela);
        return true;
    }

    // ───────────────────────── COMBATE ─────────────────────────

    /** Recebe dano; o escudo absorve primeiro. Retorna o dano que chegou ao casco. */
    public int receberDano(int dano, Tela tela) {
        int absorvido = Math.min(escudo, dano);
        escudo -= absorvido;
        int danoReal = dano - absorvido;
        casco = Math.max(0, casco - danoReal);
        if (absorvido > 0) {
            tela.linha(Tela.AZUL, "  🛡️  O escudo absorveu " + absorvido + " de dano!");
        }
        if (danoReal > 0) {
            tela.linha(Tela.VERMELHO, "  💢 Seu casco sofreu " + danoReal + " de dano!");
        }
        return danoReal;
    }

    /** Chamado ao fim de cada rodada: reator recarrega e o escudo se dissipa pela metade. */
    public void fimDaRodada() {
        energia = Math.min(energiaMax, energia + REGENERACAO_ENERGIA);
        escudo = escudo / 2;
    }

    public int reparar(int quantidade) {
        int antes = casco;
        casco = Math.min(cascoMax, casco + quantidade);
        return casco - antes;
    }

    public int recarregarEnergia(int quantidade) {
        int antes = energia;
        energia = Math.min(energiaMax, energia + quantidade);
        return energia - antes;
    }

    public void drenarEnergia(int quantidade) {
        energia = Math.max(0, energia - quantidade);
    }

    public void adicionarEscudo(int quantidade) {
        escudo += quantidade;
    }

    public void desligarEscudo() {
        escudo = 0;
    }

    public boolean usarMissil() {
        if (misseis <= 0) {
            return false;
        }
        misseis--;
        return true;
    }

    public void adicionarMisseis(int quantidade) {
        misseis += quantidade;
    }

    public void aumentarPoderDeFogo(int quantidade) {
        poderDeFogo += quantidade;
    }

    public void aumentarCascoMax(int quantidade) {
        cascoMax += quantidade;
        casco += quantidade;
    }

    // ───────────────────────── ECONOMIA / PONTOS ─────────────────────────

    public void ganharCreditos(int quantidade) {
        creditos += quantidade;
    }

    /** Remove até a quantidade pedida e retorna quanto realmente perdeu. */
    public int perderCreditos(int quantidade) {
        int perdido = Math.min(creditos, quantidade);
        creditos -= perdido;
        return perdido;
    }

    public boolean gastarCreditos(int preco) {
        if (creditos < preco) {
            return false;
        }
        creditos -= preco;
        return true;
    }

    public void registrarAbate(int pontos) {
        inimigosAbatidos++;
        pontuacao += pontos;
    }

    public void ganharPontos(int pontos) {
        pontuacao += pontos;
    }

    public boolean estaDestruida() {
        return casco <= 0;
    }

    // ───────────────────────── EXIBIÇÃO ─────────────────────────

    public void mostrarPainel(Tela tela) {
        tela.linha(Tela.NEGRITO + Tela.CIANO, "  🚀 " + nome + "  (" + modelo.getNome() + ")  —  Piloto " + piloto);
        tela.linha("     Casco   " + tela.barra(casco, cascoMax, 20, Tela.VERDE) + "  " + casco + "/" + cascoMax);
        tela.linha("     Energia " + tela.barra(energia, energiaMax, 20, Tela.AMARELO) + "  " + energia + "/" + energiaMax);
        String extraEscudo = escudo > 0 ? tela.cor(Tela.AZUL, "   🛡️ Escudo: " + escudo) : "";
        tela.linha("     🔫 Fogo: " + poderDeFogo + "   🚀 Mísseis: " + misseis
                + "   💰 Créditos: " + creditos + extraEscudo);
    }

    // ───────────────────────── GETTERS ─────────────────────────

    public String getNome() { return nome; }
    public String getPiloto() { return piloto; }
    public ModeloNave getModelo() { return modelo; }
    public int getCasco() { return casco; }
    public int getCascoMax() { return cascoMax; }
    public int getEnergia() { return energia; }
    public int getEnergiaMax() { return energiaMax; }
    public int getPoderDeFogo() { return poderDeFogo; }
    public int getMisseis() { return misseis; }
    public int getEscudo() { return escudo; }
    public int getCreditos() { return creditos; }
    public int getPontuacao() { return pontuacao; }
    public int getInimigosAbatidos() { return inimigosAbatidos; }
}
