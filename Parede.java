import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa uma parede horizontal invisível no jogo.
 * 
 * Cria barreiras físicas que impedem a passagem de personagens e
 * outros Actors do jogo, enquanto mantém-se visualmente transparente
 * para não interferir na estética do cenário. A altura é fixa enquanto
 * a largura é passada por parametro para permitir diferentes tamanhos de barreiras.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */

public class Parede extends Actor {
    private static final int LARGURA_VERTICAL = 7;
    private static final int ALTURA_HORIZONTAL = 7;
    private static final int TAMANHO_PADRAO = 100;
    
    // Construtor privado - só usamos os métodos estáticos
    private Parede(int largura, int altura) {
        GreenfootImage img = new GreenfootImage(largura, altura);
        img.fill();
        setImage(img);
        getImage().setTransparency(0);
    }
    
    public static Parede vertical() {
        return new Parede(LARGURA_VERTICAL, TAMANHO_PADRAO);
    }
    
    public static Parede horizontal() {
        return new Parede(TAMANHO_PADRAO, ALTURA_HORIZONTAL);
    }
    
    public static Parede vertical(int altura) {
        return new Parede(LARGURA_VERTICAL, altura);
    }
    
    public static Parede horizontal(int largura) {
        return new Parede(largura, ALTURA_HORIZONTAL);
    }
}