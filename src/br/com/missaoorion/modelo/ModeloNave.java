package br.com.missaoorion.modelo;

/**
 * Modelos de nave que o jogador pode escolher no início.
 */
public enum ModeloNave {

    CACA("Caça Estelar Falcão", "Rápido e letal: maior poder de fogo.", 90, 50, 14, 3),
    CARGUEIRO("Cargueiro Blindado Titã", "Um tanque voador: casco reforçado.", 120, 40, 9, 3),
    EXPLORADOR("Explorador Quântico Órion", "Reator potente: muita energia para hacks e reparos.", 92, 85, 12, 2);

    private final String nome;
    private final String descricao;
    private final int casco;
    private final int energia;
    private final int poderDeFogo;
    private final int misseis;

    ModeloNave(String nome, String descricao, int casco, int energia, int poderDeFogo, int misseis) {
        this.nome = nome;
        this.descricao = descricao;
        this.casco = casco;
        this.energia = energia;
        this.poderDeFogo = poderDeFogo;
        this.misseis = misseis;
    }

    public String getNome() { return nome; }
    public String getDescricao() { return descricao; }
    public int getCasco() { return casco; }
    public int getEnergia() { return energia; }
    public int getPoderDeFogo() { return poderDeFogo; }
    public int getMisseis() { return misseis; }
}
