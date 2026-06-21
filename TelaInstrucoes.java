import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de instruções do jogo.
 * 
 * Esta classe exibe as instruções e controles do jogo antes de iniciar
 * a partida. O jogador pode ler as orientações sobre como jogar e, ao
 * pressionar Enter, inicia o jogo na casa assombrada.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class TelaInstrucoes extends Cutscene {
    
    /**
     * Construtor da classe TelaInstrucoes.
     * 
     * Cria o mundo de instruções com dimensões 1080x700 pixels, carrega
     * a imagem de fundo com as instruções do jogo e inicia a reprodução
     * da música ambiente da tela de instruções.
     */
    public TelaInstrucoes() {    
        super();
        configurarFundo("instrucoes_fase1.png");
        tocarMusica("audio_instrucoes.wav",70);
    }
    
    /**
     * Verifica se o jogador pressionou Enter para iniciar o jogo.
     * 
     * Quando a tecla Enter é pressionada, transiciona da tela de instruções
     * para o mundo principal do jogo (Casa), onde a partida começa.
     */
    @Override
    protected void processarTeclas() {
        if(Greenfoot.isKeyDown("enter")){
            Greenfoot.setWorld(new MapaCasa());
        }
    }
}