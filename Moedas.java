import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe que representa um conjunto de moedas coletáveis no jogo.
 * 
 * As moedas são itens que o jogador pode coletar para aumentar seu
 * score durante a partida. Quando o jogador interage com as moedas, 
 * elas são adicionadas ao contador global e removidas do mundo.
 * 
 * Herda de ItemInterativo para compartilhar funcionalidades comuns
 * como detecção de proximidade do jogador e sistema de hitbox.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class Moedas extends ItemInterativo {
    
    /** Quantidade de moedas que este objeto representa */
    private int moedas;
    
    /**
     * Construtor da classe Moedas.
     * 
     * Inicializa o objeto com uma quantidade específica de moedas
     * e configura uma área de colisão mínima para detecção pelo 
     * jogador (hitbox de 10x10 pixels).
     * 
     * @param moedas Quantidade de moedas que este objeto contém
     */
    public Moedas(int moedas) {
        super(10, 10);
        this.moedas = moedas;
    }

    /**
     * Implementação do método abstrato da classe ItemInterativo.
     * Processa a coleta das moedas pelo jogador.
     * 
     * Adiciona as moedas ao contador global do jogo, exibe mensagem
     * informativa, reproduz efeito sonoro e remove este objeto do mundo.
     * 
     * @param mensagem Sistema de mensagens para exibir feedback visual ao jogador
     */
    @Override
    public void investigar(Mensagem mensagem) {
        ControladorAudio.efeitosSonoros("coletar_moedas.wav"); 
        ControladorPlayer.getInstancia().addMoeda(moedas);
        mensagemColetarMoedas(mensagem);
        if (getWorld() != null) {
            getWorld().removeObject(this);
        }
    }
    
    /**
     * Exibe mensagem informativa sobre a coleta das moedas.
     * 
     * Mensagem especial é exibida se o jogador coletou todas as
     * 10 moedas da casa, incentivando a fuga.
     * 
     * @param mensagem Sistema de mensagens do jogo
     */
    private void mensagemColetarMoedas(Mensagem mensagem) {
        if (ControladorPlayer.getInstancia().getMoedas() == 10) {
            mensagem.mostrar("Você encontrou todas as moedas da casa! Procure fugir imediatamente!");
        } else {
            mensagem.mostrar("Você encontrou " + moedas + " moedas!");
        }
    }
}