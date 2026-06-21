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
 * @since 30.11.2025
 */
public class MapaFaseDois extends Mapa {

    /** Flag para evitar múltiplas chamadas de Game Over */
    private boolean gameOverProcessado = false;

    /** HUD da Fase 2 com cronômetro */
    private HUDFaseDois hud;

    /**
     * Construtor da classe Casa.
     * 
     * Inicializa o mundo do jogo com dimensões 1080x700 pixels e carrega todos
     * os elementos necessários: cenário, mobs, HUD, pistas e sistema de áudio.
     * A posição do baú é determinada aleatoriamente no início, com um sistema
     * de trocas de cenário.
     */
    public MapaFaseDois() {    
        super(1080, 700, 1); 
        carregarMobs();
        carregarElementos();
        carregarHUD();
        carregarCenario();

        this.gameOverProcessado = false;

        ControladorAudio.tocarMusica("fase_dois.wav");
        ControladorAudio.setVolume(20);
    }

    /**
     * Método act() executado continuamente.
     * 
     * Verifica condições de derrota incluindo tempo esgotado.
     */
    public void act() {
        verificarCondicoesDerrota();
    }

    /**
     * Verifica se o jogador deve receber Game Over por tempo esgotado.
     */
    private void verificarCondicoesDerrota() {
        if (!gameOverProcessado && hud.deveMorrerPorTempo()) {
            gameOverPorTempo();
        }
    }

    /**
     * Processa Game Over por tempo esgotado.
     */
    private void gameOverPorTempo() {
        gameOverProcessado = true;
        ControladorPlayer.getInstancia().setVidas(0);

        World mundoAtual = this;
        Greenfoot.setWorld(new TelaGameover(mundoAtual));
    }

    /** 
     * CArrega os limites do cenário (as paredes). 
     */
    @Override
    protected void carregarCenario() {
        GerenciadorParedes gerenciador = new GerenciadorParedes(this, "fase2");
        gerenciador.carregarCenario();
        
        addObject(new Pedra(150), 740, 320);

        Actor jasonEspreita = new Actor() {};
        GreenfootImage img = new GreenfootImage("boss_esquerda.png");
        img.scale(70, 70);
        jasonEspreita.setImage(img);
        addObject(jasonEspreita, 1028, 692);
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
        this.hud = new HUDFaseDois(60);
        addObject(hud, 317, 37);
    }

    /**
     * Carrega os elementos do mapa.
     * 
     * Carrega a saída, as moedas e o antídoto.
     */
    @Override
    protected void carregarElementos() {
        addObject(new Moedas(3), 742, 655);
        addObject(new Moedas(2), 227, 80);

        addObject(new Antidoto(), 532, 543);

        addObject(new PassagemSecreta(), 220, 675);
    }

    /**
     * Carrega todos os mobs (personagens móveis) no jogo.
     */
    @Override
    protected void carregarMobs() {
        addObject(new Zumbi(), 260, 600);
        addObject(new Zumbi(), 190, 220);
        addObject(new Zumbi(), 765, 430);

        addObject(new Player(), 930, 25);
    }
}