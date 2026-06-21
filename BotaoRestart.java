import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o botão de reiniciar o jogo.
 * 
 * Este botão é exibido na tela de Game Over e permite que o jogador
 * reinicie sua jornada, retornando à tela de instruções para começar
 * uma nova partida. Herda todo o comportamento visual e de interação
 * da classe Botao.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class BotaoRestart extends Botao {
    /**
     * Construtor da classe BotaoRestart.
     * 
     * Inicializa o botão carregando a imagem específica do botão restart.
     * Todo o comportamento de hover e clique é herdado da classe Botao.
     */
    public BotaoRestart() {
        super("botao_restart.png");
    }
}