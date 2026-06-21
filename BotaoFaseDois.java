import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o botão de retorno ao menu principal.
 * 
 * Este botão é exibido na tela de vitória da fase 1 (TelaEscapou) e 
 * permite que o jogador avançe para a próxima fase (2). Herda todo
 * o comportamento visual e de interação da classe Botao.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class BotaoFaseDois extends Botao {
    /**
     * Construtor da classe BotaoGetBack.
     * 
     * Inicializa o botão carregando a imagem específica do botão get back.
     * Todo o comportamento de hover e clique é herdado da classe Botao.
     */
    public BotaoFaseDois() {
        super("botao_fase2.png");
        imagemNormal.scale(170, 110);
        imagemMouseSobre.scale(187, 121);
    }
}