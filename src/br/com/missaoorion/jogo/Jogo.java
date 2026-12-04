package br.com.missaoorion.jogo;

import br.com.missaoorion.fabrica.FabricaCinturaoAsteroides;
import br.com.missaoorion.fabrica.FabricaDeInimigos;
import br.com.missaoorion.fabrica.FabricaNebulosaXeno;
import br.com.missaoorion.fabrica.FabricaNucleoDoVazio;
import br.com.missaoorion.fabrica.FabricaTerritorioPirata;
import br.com.missaoorion.modelo.ModeloNave;
import br.com.missaoorion.modelo.Nave;
import br.com.missaoorion.modelo.inimigos.Inimigo;
import br.com.missaoorion.ui.Tela;

import java.util.List;
import java.util.Random;

/**
 * GRASP - Controller: coordena o fluxo do jogo (intro → setores → final),
 * mas delega o trabalho: batalhas para Batalha, criação de inimigos para as
 * fábricas (Factory Method), ataques para as estratégias (Strategy).
 */
public class Jogo {

    private final Tela tela = new Tela();
    private final Random random = new Random();
    private final Batalha batalha = new Batalha(tela, random);
    private final EventosEspaciais eventos = new EventosEspaciais(tela, random);
    private final EstacaoEspacial estacao = new EstacaoEspacial(tela);

    /** A rota da missão: cada setor é uma FÁBRICA diferente de inimigos. */
    private List<FabricaDeInimigos> criarRota() {
        return List.of(
                new FabricaCinturaoAsteroides(random),
                new FabricaTerritorioPirata(random),
                new FabricaNebulosaXeno(random),
                new FabricaNucleoDoVazio(random)
        );
    }

    public void iniciar() {
        boolean jogarDeNovo = true;
        while (jogarDeNovo) {
            mostrarAbertura();
            Nave nave = criarNave();
            boolean venceu = jogarMissao(nave);
            mostrarRelatorioFinal(nave, venceu);
            tela.linha("\n  Jogar novamente?  1 - Sim   2 - Não");
            jogarDeNovo = tela.lerOpcao("  > ", 1, 2) == 1;
        }
        tela.linha(Tela.CIANO, "\n  Obrigado por jogar MISSÃO ÓRION! Que as estrelas guiem sua rota. 🌌");
    }

    private void mostrarAbertura() {
        tela.linha(Tela.AMARELO, """

                   *        .            *          .        *
                ███╗   ███╗██╗███████╗███████╗ █████╗  ██████╗
                ████╗ ████║██║██╔════╝██╔════╝██╔══██╗██╔═══██╗
                ██╔████╔██║██║███████╗███████╗███████║██║   ██║
                ██║╚██╔╝██║██║╚════██║╚════██║██╔══██║██║   ██║
                ██║ ╚═╝ ██║██║███████║███████║██║  ██║╚██████╔╝
                ╚═╝     ╚═╝╚═╝╚══════╝╚══════╝╚═╝  ╚═╝ ╚═════╝
                          ★  Ó  R  I  O  N  ★
                   .         *        .         *        .
                """);
        tela.linha(Tela.CIANO, "      Um RPG espacial de terminal — Padrões de Projeto com Java");
        tela.linha(Tela.CIANO, "      Equipe: Weslly Santos • João Lucas • Lucas Moreira");
        tela.separador();
        tela.narrar("  Ano 3047. Uma entidade chamada RAINHA DO VAZIO está devorando sistemas solares inteiros.");
        tela.narrar("  A única arma capaz de detê-la é o Núcleo Estelar... e ele está a bordo da SUA nave.");
        tela.narrar("  Atravesse 4 setores hostis, sobreviva e acabe com essa ameaça de uma vez por todas.");
        tela.pausar();
    }

    private Nave criarNave() {
        tela.titulo("👨‍🚀 REGISTRO DE PILOTO");
        String piloto = tela.lerTexto("  Nome do piloto: ");
        if (piloto.isBlank()) {
            piloto = "Anônimo";
        }
        String nomeNave = tela.lerTexto("  Dê um nome para sua nave: ");
        if (nomeNave.isBlank()) {
            nomeNave = "Estrela Cadente";
        }

        tela.linha("\n  Escolha o modelo da nave:");
        ModeloNave[] modelos = ModeloNave.values();
        for (int i = 0; i < modelos.length; i++) {
            ModeloNave m = modelos[i];
            tela.linha("   " + (i + 1) + " - " + tela.cor(Tela.AMARELO, m.getNome()) + "  — " + m.getDescricao());
            tela.linha("       Casco " + m.getCasco() + " | Energia " + m.getEnergia()
                    + " | Fogo " + m.getPoderDeFogo() + " | Mísseis " + m.getMisseis());
        }
        ModeloNave escolhido = modelos[tela.lerOpcao("  > ", 1, modelos.length) - 1];

        Nave nave = new Nave(nomeNave, piloto, escolhido);
        tela.linha(Tela.VERDE, """

                         |
                        / \\
                       / _ \\
                      |.o '.|
                      |'._.'|
                      |     |
                    ,'|  |  |`.
                   /  |  |  |  \\
                   |,-'--|--'-.|
                """);
        tela.narrar("  Sistemas online. A " + nomeNave + " está pronta para decolar, piloto " + piloto + "!");
        tela.pausar();
        return nave;
    }

    /** Retorna true se o jogador venceu a missão. */
    private boolean jogarMissao(Nave nave) {
        List<FabricaDeInimigos> rota = criarRota();

        for (int i = 0; i < rota.size(); i++) {
            FabricaDeInimigos setor = rota.get(i);
            tela.titulo("🌌 " + setor.nomeDoSetor());
            tela.narrar("  " + setor.descricaoDoSetor());

            Inimigo inimigo = setor.spawnar();   // ← Factory Method em ação
            ResultadoBatalha resultado = batalha.lutar(nave, inimigo);

            if (resultado == ResultadoBatalha.DERROTA) {
                return false;
            }
            if (setor.setorFinal()) {
                return true;
            }
            if (resultado == ResultadoBatalha.FUGA) {
                tela.linha(Tela.AMARELO, "  Você escapou do setor, mas sem glória nem recompensa.");
            } else {
                nave.ganharPontos(50);
            }
            tela.pausar();

            eventos.sortearEvento(nave);
            if (nave.estaDestruida()) {
                return false;
            }
            estacao.visitar(nave);
        }
        return true;
    }

    private void mostrarRelatorioFinal(Nave nave, boolean venceu) {
        if (venceu) {
            nave.ganharPontos(nave.getCasco() * 3);
            tela.linha(Tela.AMARELO, """

                       .  *  .   🏆   .  *  .
                    *   VITÓRIA GALÁCTICA!   *
                       .  *  .        .  *  .
                    """);
            tela.narrar("  O Núcleo Estelar explode em luz pura. A Rainha do Vazio se desfaz em poeira de estrelas.");
            tela.narrar("  A galáxia está salva, " + nave.getPiloto() + ". Seu nome será lembrado por séculos!");
        } else {
            tela.linha(Tela.VERMELHO, """

                       ✖  ✖  ✖  ✖  ✖  ✖  ✖
                          G A M E   O V E R
                       ✖  ✖  ✖  ✖  ✖  ✖  ✖
                    """);
            tela.narrar("  A " + nave.getNome() + " virou destroços flutuando no vazio... mas toda lenda pode recomeçar.");
        }

        tela.titulo("📊 RELATÓRIO DA MISSÃO");
        tela.linha("   Piloto ............ " + nave.getPiloto());
        tela.linha("   Nave .............. " + nave.getNome() + " (" + nave.getModelo().getNome() + ")");
        tela.linha("   Inimigos abatidos . " + nave.getInimigosAbatidos());
        tela.linha("   Créditos .......... " + nave.getCreditos());
        tela.linha("   Pontuação ......... " + tela.cor(Tela.AMARELO, String.valueOf(nave.getPontuacao())));
        tela.linha("   Patente ........... " + tela.cor(Tela.NEGRITO + Tela.CIANO, patente(nave.getPontuacao(), venceu)));
    }

    private String patente(int pontos, boolean venceu) {
        if (venceu && pontos >= 2000) return "⭐⭐⭐⭐ Almirante Lendário";
        if (venceu) return "⭐⭐⭐ Capitão da Frota";
        if (pontos >= 500) return "⭐⭐ Tenente Corajoso";
        return "⭐ Cadete Espacial";
    }
}
