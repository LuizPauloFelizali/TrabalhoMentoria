import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o botão de retorno ao menu principal.
 * 
 * Este botão é exibido na tela de vitória (TelaEscapou) e permite que
 * o jogador retorne ao menu inicial após completar o jogo. Herda todo
 * o comportamento visual e de interação da classe Botao.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class BotaoGetBack extends Botao {
    /**
     * Construtor da classe BotaoGetBack.
     * 
     * Inicializa o botão carregando a imagem específica do botão get back.
     * Todo o comportamento de hover e clique é herdado da classe Botao.
     */
    public BotaoGetBack() {
        super("botao_get_back.png");
    }
}