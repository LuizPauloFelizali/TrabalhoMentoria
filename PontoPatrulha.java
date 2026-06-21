import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa um ponto de patrulha para o Sequestrador.
 * 
 * São pontos que ao serem utilizados em conjuunto
 * formam uma rota a ser seguida.
 * Eles são seguidos pelo Sequestrador enquanto o 
 * jogador não foi avistado. Ao perder o jogador de
 * vista e sair de uma perseguição, o Sequestrador 
 * retoma o PontoPatrulha mais próximo.
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali  
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 12.11.2025
 */
public class PontoPatrulha extends Actor {
    
    /**
     * Construtor da classe PontoPatrulha.
     * 
     * Cria um ator completamente transparente com uma imagem
     * mínima de 1x1 pixel, otimizada para desempenho.
     */
    public PontoPatrulha() {
        GreenfootImage imagemInvisivel = new GreenfootImage(1, 1);
        setImage(imagemInvisivel);
    }
}