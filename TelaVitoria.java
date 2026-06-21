import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela inicial/menu principal do jogo.
 * 
 * Esta classe é a tela de vitória do personagem, significa que 
 * ele resolveu todas puzzles e derrotou todos os MOB's, ele tem
 * a opção de retornar a TelaStart.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 01.12.2025
 */
public class TelaVitoria extends Cutscene {
    private BotaoRestart restart;
    /**
     * Construtor da classe TelaStart.
     * 
     * Cria o mundo inicial com dimensões 1080x700 pixels, configura o
     * volume do áudio e prepara a interface visual com a tela de vitória
     * e botão de restart.
     */
    public TelaVitoria() {    
        super(); 

        configurarFundo("tela_vitoria.png");
        tocarMusica("pre_batalha.wav", 20);

        preparar();
    }
    
    /**
     * Prepara a interface visual da tela inicial.
     * 
     * Adicionao botão que permite ao jogador 
     * iniciar o jogo. E o HUD de estatísticas.
     */
    private void preparar() {
        restart = new BotaoRestart();
        addObject(restart, 905, 585);
        
        Estatisticas statsFinais = new Estatisticas();
        addObject(statsFinais, 180, 555);
    }

    /**
     * Sobreescreve o processamento de botões que
     * fazem a transição de cenário
     */
    @Override
    protected void processarBotoes() {
        if (Greenfoot.mouseClicked(restart)) {
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new TelaStart());
            ControladorPlayer.getInstancia().resetar();
        }
    }
}
