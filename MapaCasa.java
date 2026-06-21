import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe principal do mundo do jogo, representando a casa assombrada onde ocorre a ação.
 * 
 * Esta classe é responsável por:
 * - Inicializar o cenário do jogo com posicionamento aleatório do baú
 * - Gerenciar a música de fundo (normal e de perseguição)
 * - Carregar todos os elementos do jogo (mobs, HUD, paredes, pistas)
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class MapaCasa extends Mapa {
    /** Número aleatório (0-2) que define a localização do baú no mapa */
    private int numEnigma = Greenfoot.getRandomNumber(3);

    /** Nome do arquivo de música atualmente em reprodução */
    private String musicaAtual = "";

    /** Contador usado para controlar a transição suave entre músicas após perseguição */
    private int contadorTrocaMusica = 0;

    /**
     * Construtor da classe Casa.
     * 
     * Inicializa o mundo do jogo com dimensões 1080x700 pixels e carrega todos
     * os elementos necessários: cenário, mobs, HUD, pistas e sistema de áudio.
     * A posição do baú é determinada aleatoriamente no início, com um sistema
     * de trocas de cenário.
     */
    public MapaCasa() {    
        super(1080, 700, 1); 
        prepararBaus(numEnigma);
        carregarPatrulha();
        carregarMobs();
        carregarElementos();
        carregarHUD();
        carregarCenario();
        
        ControladorPlayer.getInstancia().iniciarCronometro();
        
        ControladorAudio.tocarMusica("musica_fundo.wav");
        musicaAtual = "musica_fundo.wav";
        ControladorAudio.setVolume(20);
    }

    /**
     * Prepara o cenário de fundo com uma das três possíveis posições do baú.
     * 
     * O baú pode aparecer em três localizações diferentes:
     * - Escritório (num = 1)
     * - Sala do esqueleto (num = 2)
     * - Sala do caldeirão (num = 0)
     * 
     * @param num Número aleatório (0-2) que determina qual imagem de fundo carregar
     */
    private void prepararBaus (int num) {
        if(num == 1) {
            GreenfootImage bg = new GreenfootImage("bau_no_escritorio.png");
            bg.scale(getWidth(), getHeight());
            setBackground(bg);
        } else if(num == 2) {
            GreenfootImage bg = new GreenfootImage("bau_na_sala_do_esqueleto.png");
            bg.scale(getWidth(), getHeight());
            setBackground(bg);
        } else {
            GreenfootImage bg = new GreenfootImage("bau_na_sala_do_caldeirao.png");
            bg.scale(getWidth(), getHeight());
            setBackground(bg);
        }
    }

    /**
     * Carrega o HUD (Head-Up Display) do jogo.
     * 
     * Reseta o estado do jogo para valores iniciais e adiciona o objeto
     * HUD na posição superior esquerda da tela para exibir vidas e moedas.
     */
    @Override
    protected void carregarHUD() {
        ControladorPlayer.getInstancia().resetar();

        addObject(new HUDFaseUm(), 317, 37);
    }

    /** 
     * Carrega os limites do cenário (as paredes). 
     */
    @Override
    protected void carregarCenario() {
        GerenciadorParedes gerenciador = new GerenciadorParedes(this, "fase1");
        gerenciador.carregarCenario();
    }

    /**
     * Carrega todos os pontos de patrulha do Sequestrador no mapa.
     * 
     * Adiciona 39 pontos estrategicamente posicionados que formam o caminho
     * de patrulha que o Sequestrador percorre quando não está perseguindo
     * o jogador. Estes pontos cobrem toda a casa de forma eficiente e
     * foram posicionados de maneira estratégica.
     */
    private void carregarPatrulha() {
        PontoPatrulha pontoPatrulha = new PontoPatrulha();
        addObject(pontoPatrulha,622,415);
        PontoPatrulha pontoPatrulha2 = new PontoPatrulha();
        addObject(pontoPatrulha2,621,491);
        PontoPatrulha pontoPatrulha3 = new PontoPatrulha();
        addObject(pontoPatrulha3,620,613);
        PontoPatrulha pontoPatrulha4 = new PontoPatrulha();
        addObject(pontoPatrulha4,458,618);
        PontoPatrulha pontoPatrulha5 = new PontoPatrulha();
        addObject(pontoPatrulha5,457,495);
        PontoPatrulha pontoPatrulha6 = new PontoPatrulha();
        addObject(pontoPatrulha6,453,402);
        PontoPatrulha pontoPatrulha7 = new PontoPatrulha();
        addObject(pontoPatrulha7,446,508);
        PontoPatrulha pontoPatrulha8 = new PontoPatrulha();
        addObject(pontoPatrulha8,450,614);
        PontoPatrulha pontoPatrulha9 = new PontoPatrulha();
        addObject(pontoPatrulha9,309,614);
        PontoPatrulha pontoPatrulha10 = new PontoPatrulha();
        addObject(pontoPatrulha10,189,548);
        PontoPatrulha pontoPatrulha11 = new PontoPatrulha();
        addObject(pontoPatrulha11,121,626);
        PontoPatrulha pontoPatrulha12 = new PontoPatrulha();
        addObject(pontoPatrulha12,265,618);
        PontoPatrulha pontoPatrulha13 = new PontoPatrulha();
        addObject(pontoPatrulha13,448,619);
        PontoPatrulha pontoPatrulha14 = new PontoPatrulha();
        addObject(pontoPatrulha14,623,621);
        PontoPatrulha pontoPatrulha15 = new PontoPatrulha();
        addObject(pontoPatrulha15,829,618);
        PontoPatrulha pontoPatrulha16 = new PontoPatrulha();
        addObject(pontoPatrulha16,826,480);
        PontoPatrulha pontoPatrulha17 = new PontoPatrulha();
        addObject(pontoPatrulha17,997,461);
        PontoPatrulha pontoPatrulha18 = new PontoPatrulha();
        addObject(pontoPatrulha18,688,498);
        PontoPatrulha pontoPatrulha19 = new PontoPatrulha();
        addObject(pontoPatrulha19,614,503);
        PontoPatrulha pontoPatrulha20 = new PontoPatrulha();
        addObject(pontoPatrulha20,615,314);
        PontoPatrulha pontoPatrulha21 = new PontoPatrulha();
        addObject(pontoPatrulha21,874,301);
        PontoPatrulha pontoPatrulha22 = new PontoPatrulha();
        addObject(pontoPatrulha22,620,312);
        PontoPatrulha pontoPatrulha23 = new PontoPatrulha();
        addObject(pontoPatrulha23,616,200);
        PontoPatrulha pontoPatrulha24 = new PontoPatrulha();
        addObject(pontoPatrulha24,686,89);
        PontoPatrulha pontoPatrulha25 = new PontoPatrulha();
        addObject(pontoPatrulha25,855,146);
        PontoPatrulha pontoPatrulha26 = new PontoPatrulha();
        addObject(pontoPatrulha26,976,59);
        PontoPatrulha pontoPatrulha27 = new PontoPatrulha();
        addObject(pontoPatrulha27,621,136);
        PontoPatrulha pontoPatrulha28 = new PontoPatrulha();
        addObject(pontoPatrulha28,617,303);
        PontoPatrulha pontoPatrulha29 = new PontoPatrulha();
        addObject(pontoPatrulha29,423,298);
        PontoPatrulha pontoPatrulha30 = new PontoPatrulha();
        addObject(pontoPatrulha30,451,55);
        PontoPatrulha pontoPatrulha31 = new PontoPatrulha();
        addObject(pontoPatrulha31,117,78);
        PontoPatrulha pontoPatrulha32 = new PontoPatrulha();
        addObject(pontoPatrulha32,242,149);
        PontoPatrulha pontoPatrulha33 = new PontoPatrulha();
        addObject(pontoPatrulha33,197,352);
        PontoPatrulha pontoPatrulha34 = new PontoPatrulha();
        addObject(pontoPatrulha34,124,451);
        PontoPatrulha pontoPatrulha35 = new PontoPatrulha();
        addObject(pontoPatrulha35,191,353);
        PontoPatrulha pontoPatrulha36 = new PontoPatrulha();
        addObject(pontoPatrulha36,208,290);
        PontoPatrulha pontoPatrulha37 = new PontoPatrulha();
        addObject(pontoPatrulha37,383,306);
        PontoPatrulha pontoPatrulha38 = new PontoPatrulha();
        addObject(pontoPatrulha38,618,310);
        PontoPatrulha pontoPatrulha39 = new PontoPatrulha();
        addObject(pontoPatrulha39,617,506);
    }

    /**
     * Carrega o baú, porta de fuga, cartas (pistas) e moedas no mapa.
     * 
     * A posição destes elementos varia de acordo com o valor de numEnigma,
     * garantindo que o jogador encontre o baú em diferentes localizações
     * a cada partida. As cartas e moedas são sempre posicionadas nos mesmos
     * locais para manter a consistência do design de níveis.
     */
    @Override
    protected void carregarElementos() {
        if(numEnigma == 1) {
            addObject(new Bau(), 804, 354);
            addObject(new PortaFuga(), 1057, 639);

            addObject(new Carta(1, this), 1000, 303);
            addObject(new Carta(2, this), 708, 68);
            addObject(new Carta(3, this), 331, 464);

            addObject(new Moedas(5), 205, 655);
            addObject(new Moedas(2), 115, 140);
            addObject(new Moedas(3), 939, 104); 
        } else if(numEnigma == 2) {
            addObject(new Bau(), 168, 466);
            addObject(new PortaFuga(), 1057, 639);

            addObject(new Carta(1, this), 1000, 303);
            addObject(new Carta(2, this), 718, 99);
            addObject(new Carta(3, this), 331, 464);

            addObject(new Moedas(5), 205, 655);
            addObject(new Moedas(2), 115, 140);
            addObject(new Moedas(3), 939, 104); 
        } else {
            addObject(new Bau(), 730, 524);
            addObject(new PortaFuga(), 1057, 639);

            addObject(new Carta(1, this), 1000, 303);
            addObject(new Carta(2, this), 708, 68);
            addObject(new Carta(3, this), 331, 464);

            addObject(new Moedas(5), 205, 655);
            addObject(new Moedas(2), 115, 140);
            addObject(new Moedas(3), 939, 104); 
        }
    }

    /**
     * Carrega todos os mobs (personagens móveis) no jogo.
     * 
     * Todos os mobs são posicionados de forma a criar um início tranquilo e
     * um meio-fim desafiador.
     */
    @Override
    protected void carregarMobs() {
        Fantasma fantasma1 = new Fantasma();
        addObject(fantasma1,935,484);
        Fantasma fantasma2 = new Fantasma();
        addObject(fantasma2,949,429);
        Fantasma fantasma3 = new Fantasma();
        addObject(fantasma3,1014,471);

        Sequestrador sequestrador = new Sequestrador(); 
        addObject(sequestrador, 617, 349);

        Player player = new Player();
        addObject(player, 199, 385);
    }
}