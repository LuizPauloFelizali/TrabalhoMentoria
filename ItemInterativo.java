import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe abstrata que permite a implementação
 * de subclasses interagíveis.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 02.12.2025
 */

public abstract class ItemInterativo extends Actor {
    protected boolean jogadorPerto = false;
    protected int larguraHitbox;
    protected int alturaHitbox;
    
    /**
     * Contrutor da classe.
     */
    public ItemInterativo(int largura, int altura) {
        this.larguraHitbox = largura;
        this.alturaHitbox = altura;
        criarHitbox();
    }
    
    /** 
     * Cria a hitbox padrão invisível para os iteis.
     */
    protected void criarHitbox() {
        GreenfootImage img = new GreenfootImage(1, 1);
        img.scale(larguraHitbox, alturaHitbox);
        setImage(img);
    }
    
    public void act() {
        jogadorPerto = isTouching(Player.class);
    }
    
    /**
     * Verifica se há jogador por perto.
     */
    public boolean isJogadorPerto() {
        return jogadorPerto;
    }
    
    /** 
     * Método abstrato, para cara classe implementá-lo.
     */
    public abstract void investigar(Mensagem mensagem);
}