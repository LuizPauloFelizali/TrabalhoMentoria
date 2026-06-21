import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Base para todas as passagens/portas do jogo.
 * Implementa hitbox invisível e detecção básica do jogador.
 * Subclasses definem requisitos e comportamento específico.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 01.12.2025
 */
public abstract class Saida extends Actor {
    protected boolean jogadorPerto = false;
    protected final int larguraHitbox, alturaHitbox;
    
    /** 
     * Cria passagem com hitbox invisível do tamanho especificado 
     */
    protected Saida(int larguraHitbox, int alturaHitbox) {
        this.larguraHitbox = larguraHitbox;
        this.alturaHitbox = alturaHitbox;
        criarHitboxInvisivel();
    }

    /**
     * Configura imagem transparente para colisão 
     */
    private void criarHitboxInvisivel() {
        GreenfootImage img = new GreenfootImage(1, 1);
        img.scale(larguraHitbox, alturaHitbox);
        setImage(img);
    }
    
    /** 
     * Atualiza proximidade e executa comportamento específico 
     */
    public void act() {
        jogadorPerto = isTouching(Player.class);
    }
    
    /** 
     * Tenta usar a passagem se requisitos forem atendidos 
     */
    public void tentarUsar(Mensagem mensagem) {
        if (requisitosAtendidos()) {
            usarPassagem(mensagem);
        } else {
            requisitosFaltando(mensagem);
        }
    }
    
    /** 
     * VERIFICA REQUISITOS - implementar nas subclasses 
     */
    protected abstract boolean requisitosAtendidos();
    
    /** 
     * AÇÃO AO USAR - implementar nas subclasses 
     */
    protected abstract void usarPassagem(Mensagem mensagem);
    
    /** 
     * MENSAGEM SE FALTAR REQUISITOS - implementar nas subclasses 
     */
    protected abstract void requisitosFaltando(Mensagem mensagem);
    
    /** 
     * Retorna se jogador está próximo para interação 
     */
    public boolean isJogadorPerto() {
        return jogadorPerto;
    }
}