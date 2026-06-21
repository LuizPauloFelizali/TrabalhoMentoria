import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe que representa uma pedra como obstáculo no jogo.
 * 
 * Cria um obstáculo físico que impede a passagem de personagens e
 * outros Actors do jogo. Diferente das paredes invisíveis, as pedras
 * são visíveis e fazem parte do cenário da floresta na Fase 2.
 * 
 * Possui hitbox circular customizável, menor que a imagem visual.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.1.0 
 * @since 03.12.2025
 */
public class Pedra extends Actor {
    /** Tamanho padrão da pedra em pixels */
    private static final int TAMANHO_PADRAO = 50;
    
    /** Raio da hitbox circular (percentual do tamanho da imagem) */
    private static final double FATOR_HITBOX = 0.50; // 50% do tamanho
    
    /** Raio da hitbox em pixels */
    private int raioHitbox;
    
    /**
     * Construtor padrão da classe Pedra.
     * 
     * Inicializa a pedra com tamanho padrão e carrega a imagem
     * correspondente do diretório de recursos.
     */
    public Pedra() {
        this(TAMANHO_PADRAO);
    }
    
    /**
     * Construtor com tamanho personalizado.
     * 
     * Permite criar pedras de diferentes tamanhos para variar
     * os obstáculos no cenário.
     * 
     * @param tamanho Tamanho desejado para a pedra em pixels
     */
    public Pedra(int tamanho) {
        GreenfootImage imagem = new GreenfootImage("pedra.png");
        imagem.scale(tamanho, tamanho);
        setImage(imagem);
        
        // Calcula o raio da hitbox circular (menor que a imagem)
        raioHitbox = (int)(tamanho * FATOR_HITBOX);
    }
    
    /**
     * Verifica se um ponto específico está dentro da hitbox circular da pedra.
     * 
     * Este método é usado pelo sistema de colisão baseado em offset.
     * 
     * @param pontoX Posição X do ponto a verificar
     * @param pontoY Posição Y do ponto a verificar
     * @return true se o ponto está dentro da hitbox circular, false caso contrário
     */
    public boolean pontoEstaDentro(int pontoX, int pontoY) {
        // Calcula distância entre o ponto e o centro da pedra
        int dx = pontoX - getX();
        int dy = pontoY - getY();
        double distancia = Math.sqrt(dx * dx + dy * dy);
        
        // Verifica se está dentro do raio da hitbox
        return distancia <= raioHitbox;
    }
    
    /**
     * Retorna o raio da hitbox circular.
     * 
     * @return Raio da hitbox em pixels
     */
    public int getRaioHitbox() {
        return raioHitbox;
    }
}