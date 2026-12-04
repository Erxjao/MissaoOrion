package br.com.missaoorion.jogo;

import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.ui.Tela;

/**
 * Loja entre os setores: o jogador gasta créditos para se preparar.
 */
public class EstacaoEspacial {

    private static final int PRECO_REPARO = 40;
    private static final int PRECO_ENERGIA = 25;
    private static final int PRECO_MISSEIS = 35;
    private static final int PRECO_CANHAO = 60;
    private static final int PRECO_BLINDAGEM = 70;

    private final Tela tela;

    public EstacaoEspacial(Tela tela) {
        this.tela = tela;
    }

    public void visitar(Nave nave) {
        tela.titulo("🛰️  ESTAÇÃO ESPACIAL 'BOA VIAGEM' — Docagem concluída");
        tela.narrar("  Robô atendente: \"Bem-vindo, piloto " + nave.getPiloto() + "! Do que sua nave precisa hoje?\"");

        boolean naLoja = true;
        while (naLoja) {
            tela.linha();
            nave.mostrarPainel(tela);
            tela.linha();
            item(1, "🔧 Reparar casco (+40)", PRECO_REPARO);
            item(2, "⚡ Recarregar energia (+40)", PRECO_ENERGIA);
            item(3, "🚀 Comprar 2 mísseis", PRECO_MISSEIS);
            item(4, "🔫 Upgrade de canhão (+3 fogo)", PRECO_CANHAO);
            item(5, "🧱 Blindagem extra (+20 casco máx)", PRECO_BLINDAGEM);
            tela.linha("   6 - 🌌 Partir para o próximo setor");
            int opcao = tela.lerOpcao("  > ", 1, 6);

            switch (opcao) {
                case 1 -> comprar(nave, PRECO_REPARO, () ->
                        tela.linha(Tela.VERDE, "  Casco reparado em " + nave.reparar(40) + " pontos."));
                case 2 -> comprar(nave, PRECO_ENERGIA, () ->
                        tela.linha(Tela.VERDE, "  Reator recarregado em " + nave.recarregarEnergia(40) + " pontos."));
                case 3 -> comprar(nave, PRECO_MISSEIS, () -> {
                    nave.adicionarMisseis(2);
                    tela.linha(Tela.VERDE, "  2 mísseis carregados. Total: " + nave.getMisseis());
                });
                case 4 -> comprar(nave, PRECO_CANHAO, () -> {
                    nave.aumentarPoderDeFogo(3);
                    tela.linha(Tela.VERDE, "  Canhão calibrado! Poder de fogo agora: " + nave.getPoderDeFogo());
                });
                case 5 -> comprar(nave, PRECO_BLINDAGEM, () -> {
                    nave.aumentarCascoMax(20);
                    tela.linha(Tela.VERDE, "  Placas de titânio instaladas! Casco máximo: " + nave.getCascoMax());
                });
                default -> {
                    tela.narrar("  Robô atendente: \"Boa sorte lá fora. Tente voltar inteiro!\"");
                    naLoja = false;
                }
            }
        }
    }

    private void item(int numero, String texto, int preco) {
        tela.linha("   " + numero + " - " + String.format("%-36s", texto) + tela.cor(Tela.AMARELO, "💰 " + preco));
    }

    private void comprar(Nave nave, int preco, Runnable efeito) {
        if (nave.gastarCreditos(preco)) {
            efeito.run();
        } else {
            tela.linha(Tela.VERMELHO, "  ❌ Créditos insuficientes! (precisa de " + preco + ")");
        }
    }
}
