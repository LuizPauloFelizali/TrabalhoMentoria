import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe abstrata para criação de mapas.
 * Fornece a estrutura básica que todas as fases devem seguir,
 * obrigando as subclasses a implementarem carregamento de HUD,
 * elementos, mobs e cenário.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public abstract class Mapa extends World
{
    /**
     * Construtor da classe Mapa.
     * 
     * @param largura do mundo
     * @param aaltura do mundo
     * @param tamanho dos pixels
     */
    public Mapa(int largura, int altura, int px)
    {    
        super(largura, altura, px); 
    }

    /**
     * Carrega o HUD da fase.
     */
    protected abstract void carregarHUD();

    /**
     * Carrega elementos do mapa, como moedas,
     * interagíiveis, portas etc.
     */
    protected abstract void carregarElementos();

    /**
     * Carrega todos os mobs/personagens móveis,
     * como inimigos e jogador.
     */
    protected abstract void carregarMobs();

    /**
     * Carrega o cenário estático,
     * como paredes e objetos do ambiente.
     */
    protected abstract void carregarCenario();
}