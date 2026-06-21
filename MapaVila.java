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
public class MapaVila extends Mapa {

    /**
     * Construtor da classe Casa.
     * 
     * Inicializa o mundo do jogo com dimensões 1080x700 pixels e carrega todos
     * os elementos necessários: cenário, mobs, HUD, pistas e sistema de áudio.
     * A posição do baú é determinada aleatoriamente no início, com um sistema
     * de trocas de cenário.
     */
    public MapaVila() {    
        super(1080, 700, 1); 
        carregarMobs();
        carregarElementos();
        carregarHUD();
        carregarCenario();

        ControladorAudio.tocarMusica("musica_fundo.wav");
        ControladorAudio.setVolume(20);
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
        addObject(new HUD(), 340, 37);
    }

    /** 
     * Carrega os limites do cenário (as paredes). 
     */
    @Override
    protected void carregarCenario() {
        GerenciadorParedes gerenciador = new GerenciadorParedes(this, "faseVila");
        gerenciador.carregarCenario();
    }
    
    /**
     * Carrega os elementos do mapa.
     * 
     * Carrega a saída, as moedas e o antídoto.
     */
    @Override
    protected void carregarElementos() {
        addObject(new PortaLojaDeArmas(), 590, 85);
        
        addObject(new PassagemSaidaVila(), 502, 660);
    }

    /**
     * Carrega todos os mobs (personagens móveis) no jogo.
     */
    @Override
    protected void carregarMobs() {
        //zumbis

        addObject(new Player(), 515, 525);
    }
}