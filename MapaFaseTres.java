import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe principal do mundo do jogo, representando a casa assombrada onde ocorre a ação.
 * 
 * Esta classe é responsável por:
 * - Inicializar o cenário do jogo com posicionamentos preestabeleciddos
 * - Gerenciar a música de fundo (normal e de perseguição).
 * - Carregar todos os elementos do jogo (mobs, HUD, paredes, pistas)
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 01.12.2025
 */
public class MapaFaseTres extends Mapa {
    private Boss boss;
    private HUDFaseTres hud;
    /**
     * Construtor da classe Casa.
     * 
     * Inicializa o mundo do jogo com dimensões 1080x700 pixels e carrega todos
     * os elementos necessários: cenário, mobs, HUD, pistas e sistema de áudio.
     * A posição do baú é determinada aleatoriamente no início, com um sistema
     * de trocas de cenário.
     */
    public MapaFaseTres() {    
        super(1080, 700, 1); 
        carregarMobs();
        carregarElementos();
        carregarHUD();
        carregarFundo();
        carregarCenario();

        ControladorAudio.tocarMusica("musica_fase3.wav");
        ControladorAudio.setVolume(40);
    }
    
    /**
     * Carrega o backgroud.
     */
    private void carregarFundo() {
        GreenfootImage bg = new GreenfootImage("mapa_fase3.png");
        bg.scale(getWidth(), getHeight());
        setBackground(bg);
    }
    
    /**
     * Carrega o HUD (Head-Up Display) do jogo.
     * 
     * Reseta o estado do jogo para valores iniciais e adiciona o objeto
     * HUD na posição superior esquerda da tela para exibir vidas, moedas
     * e o cronômetro para achar o antídoto.
     */
    @Override
    protected void carregarHUD() {
        hud = new HUDFaseTres(boss);
        addObject(hud, 445, 30);
    }

    /**
     * Carrega os elementos do mapa.
     * 
     * Carrega a saída, as moedas e o antídoto.
     */
    @Override
    protected void carregarElementos() {
    }

    /** 
     * Carrega os limites do cenário (as paredes). 
     */
    @Override
    protected void carregarCenario() {
        GerenciadorParedes gerenciador = new GerenciadorParedes(this, "fase3");
        gerenciador.carregarCenario();
    }

    /**
     * Carrega todos os mobs (personagens móveis) no jogo.
     */
    @Override
    protected void carregarMobs() {
        boss = new Boss();
        addObject(boss, 555, 125);
        
        addObject(new Zumbi(), 318, 120);
        addObject(new Zumbi(), 382, 88);
        addObject(new Zumbi(), 454, 77);
        addObject(new Zumbi(), 509, 70);
        addObject(new Zumbi(), 583, 70);
        addObject(new Zumbi(), 638, 77);
        addObject(new Zumbi(), 700, 88);
        addObject(new Zumbi(), 761, 120);
        
        addObject(new Player(), 540, 590);
    }
}