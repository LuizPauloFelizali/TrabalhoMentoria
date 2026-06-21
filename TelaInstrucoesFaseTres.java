import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de instruções do jogo da fase 3.
 * 
 * Esta classe exibe as instruções e controles do jogo antes de iniciar
 * a partida. O jogador pode ler as orientações sobre como jogar e, ao
 * pressionar 'enter', inicia a batalha final (fase 3).
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class TelaInstrucoesFaseTres extends Cutscene {
    
    /**
     * Construtor da classe TelaInstrucoesFaseTres.
     * 
     * Cria o mundo de instruções utilizando a classe base 'Cutscene',
     * configura o fundo com as instruções da vila e inicia a
     * reprodução da música ambiente da tela de instruções.
     */
    public TelaInstrucoesFaseTres() {    
        super();
        configurarFundo("instrucoes_fase3.png");
        tocarMusica("audio_instrucoes.wav", 70);
    }
    
    /**
     * Processa teclas pressionadas para navegação entre telas.
     * Sobrescreve o método da classe-mãe 'Cutscene'.
     */
    @Override
    protected void processarTeclas() {
        if(Greenfoot.isKeyDown("enter")){
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new TelaSaindoVila());
        }
    }
}