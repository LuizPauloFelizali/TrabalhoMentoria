import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o catálogo da loja do jogo.
 * 
 * Esta classe exibe os itens disponíveis para compra na loja:
 * - Arma 1: Custa 10 moedas (tecla '1')
 * - Arma 2: Gratuita (tecla '2')
 * - Analgésicos: Recupera vida (tecla 'A')
 * 
 * O jogador pode comprar itens e retornar ao mapa da vila ao pressionar Enter.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 3.0.0 
 * @since 02.12.2025
 */
public class TelaCatalogo extends Cutscene {

    /** Referência ao mundo MapaVila para retornar */
    private MapaVila mapaVila;

    /** Cooldown para evitar múltiplas compras com uma tecla pressionada */
    private int cooldownCompra = 0;

    /** Constantes de preços */
    private static final int PRECO_ARMA_1 = 10;
    private static final int PRECO_ARMA_2 = 0;
    private static final int PRECO_ANALGESICO = 5;

    /**
     * Construtor da classe TelaCatalogo.
     * 
     * Cria o mundo do catálogo com dimensões padrão da classe base,
     * carrega a imagem de fundo com os itens da loja e inicia a
     * reprodução da música ambiente do catálogo.
     */
    public TelaCatalogo() {    
        super();
        this.mapaVila = null;
        
        limparBufferTeclado();
        carregarHUD();
        configurarFundo("catalogo_loja.png");
        tocarMusica("audio_instrucoes.wav", 70);
    }

    /**
     * Construtor que recebe o MapaVila de origem.
     * 
     * Permite retornar ao mundo exato de onde veio, preservando
     * o estado do jogo (posição do player, inimigos, etc.).
     * 
     * @param mapaVila O mundo MapaVila de onde o jogador veio
     */
    public TelaCatalogo(MapaVila mapaVila) {
        this();
        this.mapaVila = mapaVila;
    }

    /**
     * Método act() executado continuamente enquanto o catálogo é exibido.
     * 
     * Monitora compras de itens e retorno ao mapa. Sobrescreve o
     * método da classe base para adicionar lógica específica do catálogo.
     */
    @Override
    public void act() {
        super.act(); 
        
        if (cooldownCompra > 0) {
            cooldownCompra--;
        }
        
        verificarCompras();
        verificarRetorno();
    }
    
    /**
     * Apenas evita que o jogador pressione 'enter' de maneira equivocada.
     * Mantido da versão anterior sem alterações.
     */
    private void limparBufferTeclado() {
        Greenfoot.getKey();
        Greenfoot.delay(10);
    }

    /**
     * Carrega o HUD (Head-Up Display) do jogo.
     * 
     * Mostra a quantidade de vidas e moedas que o jogador possui.
     * Mantido da versão anterior sem alterações.
     */
    private void carregarHUD() {
        addObject(new HUD(), 799, 37);
    }
    
    /**
     * Verifica se o jogador está tentando comprar algum item.
     * 
     * Processa as teclas '1', '2' e 'A' para compras de armas e analgésicos.
     * Mantido da versão anterior sem alterações.
     */
    private void verificarCompras() {
        if (cooldownCompra > 0) return;

        // Comprar Arma 1 (tecla '1')
        if (Greenfoot.isKeyDown("1")) {
            comprarArma1();
            cooldownCompra = 15;
        }

        // Comprar Arma 2 (tecla '2')
        else if (Greenfoot.isKeyDown("2")) {
            comprarArma2();
            cooldownCompra = 15;
        }

        // Comprar Analgésico (tecla 'A')
        else if (Greenfoot.isKeyDown("a")) {
            comprarAnalgesico();
            cooldownCompra = 15;
        }
    }

    /** 
     * Apenas emite o efeito sonoro de compra.
     * Mantido da versão anterior sem alterações.
     */
    private void somCompra() {
        ControladorAudio.efeitosSonoros("compra.wav");
    }

    /**
     * Processa a compra da Arma 1.
     * 
     * Custa 10 moedas. Verifica se o jogador tem moedas suficientes,
     * deduz o valor e equipa a arma (dando acesso ao sistema de disparo).
     * Mantido da versão anterior sem alterações.
     */
    private void comprarArma1() {
        ControladorPlayer stats = ControladorPlayer.getInstancia();

        if (stats.getMoedas() >= PRECO_ARMA_1) {
            stats.removerMoedas(PRECO_ARMA_1);
            stats.setArmaAtual(1); // Define arma 1 e marca temArma = true

            mensagem.mostrar("Arma 1 comprada! Moedas restantes: " + stats.getMoedas(), 120);
            somCompra();

        } else {
            // Moedas insuficientes
            mensagem.mostrar("Moedas insuficientes! Necessário: " + PRECO_ARMA_1 + ", Você tem: " + stats.getMoedas(), 120);
        }
    }

    /**
     * Processa a compra da Arma 2.
     * 
     * Arma gratuita, apenas equipa (dando acesso ao sistema de disparo).
     * Mantido da versão anterior sem alterações.
     */
    private void comprarArma2() {
        ControladorPlayer stats = ControladorPlayer.getInstancia();
        stats.setArmaAtual(2); // Define arma 2 e marca temArma = true

        mensagem.mostrar("Arma 2 equipada! (Gratuita!) Moedas restantes: " + stats.getMoedas(), 120);
        somCompra();
    }

    /**
     * Processa a compra de Analgésicos.
     * 
     * Recupera vida do jogador. Verifica se tem moedas suficientes
     * e se a vida não está cheia.
     * Mantido da versão anterior sem alterações.
     */
    private void comprarAnalgesico() {
        ControladorPlayer stats = ControladorPlayer.getInstancia();

        // Verifica se vida já está cheia
        if (stats.getVidaAtual() >= stats.getVidaMaxima()) {
            mensagem.mostrar("Vida já está cheia!", 120);
            return;
        }

        // Verifica moedas
        if (stats.getMoedas() >= PRECO_ANALGESICO) {
            stats.removerMoedas(PRECO_ANALGESICO);
            stats.recuperarVida(3);

            mensagem.mostrar("Analgésico comprado! Vida: " + stats.getVidaAtual() + 
                "/" + stats.getVidaMaxima(), 120);
            somCompra();

        } else {
            mensagem.mostrar("Moedas insuficientes! Necessário: " + PRECO_ANALGESICO + 
                ", Você tem: " + stats.getMoedas(), 120);
        }
    }

    /**
     * Verifica se o jogador pressionou Enter para retornar ao mapa da vila.
     * 
     * Retorna ao MapaVila preservando o estado do jogo.
     * Mantido da versão anterior sem alterações.
     */
    private void verificarRetorno() {
        if (Greenfoot.isKeyDown("enter")) {
            if (mapaVila != null) {
                Greenfoot.setWorld(mapaVila);
            } else {
                Greenfoot.setWorld(new MapaVila());
            }
        }
    }
}