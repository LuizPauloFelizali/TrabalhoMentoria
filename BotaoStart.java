import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o botão de iniciar o jogo na tela inicial.
 * 
 * Este botão é exibido na tela principal e permite que o jogador inicie
 * sua jornada, levando-o à tela de instruções. Herda todo o comportamento
 * visual e de interação da classe Botao.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class BotaoStart extends Botao {
    
    /**
     * Construtor da classe BotaoStart.
     * 
     * Inicializa o botão carregando a imagem específica do botão start.
     * Todo o comportamento de hover e clique é herdado da classe Botao.
     */
    public BotaoStart() {
        super("botao_start.png");
    }
}