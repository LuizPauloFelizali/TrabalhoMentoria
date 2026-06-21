import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela inicial da loja do jogo.
 * 
 * Esta tela serve como entrada para a loja, onde o jogador pode
 * escolher entrar no catálogo (tecla Enter) ou voltar ao mapa (tecla Esc).
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 02.12.2025
 */
public class TelaLoja extends Cutscene {

    /** Referência ao mundo MapaVila para retornar */
    private MapaVila mapaVila;

    /**
     * Construtor da classe TelaLoja.
     * 
     * Cria o mundo da loja utilizando a classe base 'Cutscene',
     * configura o fundo com a imagem da loja e inicia a
     * reprodução da música ambiente.
     */
    public TelaLoja() {    
        super();
        this.mapaVila = null;

        configurarFundo("tela_loja.png");
        tocarMusica("audio_instrucoes.wav", 70);
    }

    /**
     * Construtor que recebe o MapaVila de origem.
     * 
     * @param mapaVila O mundo MapaVila de onde o jogador veio
     */
    public TelaLoja(MapaVila mapaVila) {
        this();
        this.mapaVila = mapaVila;
    }

    /**
     * Processa teclas pressionadas para navegação entre telas.
     * Sobrescreve o método da classe-mãe 'Cutscene'.
     */
    @Override
    protected void processarTeclas() {
        // Enter: Vai para o catálogo
        if (Greenfoot.isKeyDown("enter")) {
            if (mapaVila != null) {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(new TelaCatalogo(mapaVila));
            } else {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(new TelaCatalogo());
            }
        }

        // Esc: Volta ao mapa
        else if (Greenfoot.isKeyDown("escape")) {
            if (mapaVila != null) {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(mapaVila);
            } else {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(new MapaVila());
            }
        }
    }
}