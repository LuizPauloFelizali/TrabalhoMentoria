import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela inicial/menu principal do jogo.
 * 
 * Esta classe é o primeiro mundo exibido quando o jogo é iniciado.
 * Apresenta a arte do jogo e um botão para o jogador começar sua jornada
 * pela casa assombrada.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class TelaStart extends Cutscene {
    private BotaoStart start;
    /**
     * Construtor da classe TelaStart.
     * 
     * Cria o mundo inicial com dimensões 1080x700 pixels, configura o
     * volume do áudio e prepara a interface visual com a tela de abertura
     * e botão de início.
     */
    public TelaStart() {    
        super(); 

        configurarFundo("tela_start.png");
        tocarMusica("audio_tela_inicial.wav", 20);

        preparar();
    }

    /**
     * Prepara a interface visual da tela inicial.
     * 
     * Adicionao botão que permite ao jogador 
     * iniciar o jogo.
     */
    private void preparar() {
        start = new BotaoStart();
        addObject(start, 225, 530);
    }

    /**
     * Sobreescreve o processamento de botões que
     * fazem a transição de cenário
     */
    @Override
    protected void processarBotoes() {
        if (Greenfoot.mouseClicked(start)) {
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new TelaInstrucoes());
        }
    }
}
