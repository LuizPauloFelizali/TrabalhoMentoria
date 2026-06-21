import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe que representa uma carta coletável no jogo.
 * 
 * As cartas são itens de história que contêm pistas e narrativas.
 * Quando o jogador interage com uma carta, um mundo específico
 * é aberto para exibir seu conteúdo.
 * 
 * Herda de ItemInterativo para funcionalidades comuns de interação.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 02.12.2025
 */
public class Carta extends ItemInterativo {
    
    /** Número identificador da carta */
    private int numeroCarta;
    
    /** Mundo de origem para retorno após ler a carta */
    private World mundoMapa;
    
    /**
     * Construtor da classe Carta.
     * 
     * Inicializa a carta com um número identificador e uma referência
     * ao mundo de origem. Configura uma hitbox mínima para detecção.
     * 
     * @param numeroCarta Número identificador da carta
     * @param mundoMapa Mundo de origem para retorno após leitura
     */
    public Carta(int numeroCarta, World mundoMapa) {
        super(1, 1);
        this.numeroCarta = numeroCarta;
        this.mundoMapa = mundoMapa;
    }
    
    /**
     * Sobrescreve o método act() para detectar interação automática.
     * 
     * Quando o jogador está próximo e pressiona 'E', a carta é aberta
     * automaticamente chamando o método investigar().
     */
    @Override
    public void act() {
        super.act();
        
        if (jogadorPerto && Greenfoot.isKeyDown("e")) {
            investigar(null);
        }
    }
    
    /**
     * Implementação do método abstrato da classe ItemInterativo.
     * Abre a carta para leitura.
     * 
     * Altera o mundo atual para o MundoCarta correspondente ao número
     * da carta, permitindo ao jogador ler seu conteúdo.
     * 
     * @param mensagem Sistema de mensagens (não utilizado nesta implementação)
     */
    @Override
    public void investigar(Mensagem mensagem) {
        abrirCarta();
    }
    
    /**
     * Abre a carta para leitura.
     * 
     * Transiciona para o MundoCarta específico, passando o número
     * da carta e o mundo de origem para possível retorno.
     */
    private void abrirCarta() {
        Greenfoot.setWorld(new MundoCarta(numeroCarta, mundoMapa));
    }
}