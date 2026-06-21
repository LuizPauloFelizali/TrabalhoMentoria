import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de Game Over do jogo.
 * 
 * Esta classe é exibida quando o jogador perde todas as vidas ou é capturado
 * pelo Sequestrador. Mostra uma tela de derrota e reproduz uma música de
 * game over. O jogador pode reiniciar o jogo através do botão de restart.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class TelaGameover extends Cutscene {
    private BotaoRestart restart;
    private World mundoAtual;
    /**
     * Construtor da classe TelaGameover.
     * 
     * Cria o mundo de Game Over com dimensões 1080x700 pixels, inicia a
     * reprodução da música de derrota e prepara a interface visual com
     * a tela de Game Over e botão de reinício.
     * 
     * @param fase onde foi chamado.
     */
    public TelaGameover(World mundoAtual) {    
        super();
        configurarFundo("tela_gameover.png");
        tocarMusica("audio_game_over.wav", 65);
        this.mundoAtual = mundoAtual;
        preparar();
    }

    /**
     * Adiciona o botão da tela de Game Over.
     */
    private void preparar() {
        restart = new BotaoRestart();
        addObject(restart, 925, 605);
        
        Estatisticas statsFinais = new Estatisticas();
        addObject(statsFinais, 180, 580);
    }

    /**
     * Sobreescreve o processamento de botões que
     * fazem a trsansição de cenário.
     */
    @Override
    protected void processarBotoes() {
        if (Greenfoot.mouseClicked(restart)) {
            if(mundoAtual instanceof MapaCasa) {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(new TelaStart());
                ControladorPlayer.getInstancia().iniciarCronometro();
            }
            if(mundoAtual instanceof MapaFaseDois) {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(new TelaFuga());
                ControladorPlayer.getInstancia().setVidas(3);
                ControladorPlayer.getInstancia().iniciarCronometro();
            }
            if(mundoAtual instanceof MapaFaseTres) {
                ControladorAudio.pararMusica();
                Greenfoot.setWorld(new MapaVila());
                ControladorPlayer.getInstancia().setMoedas(5);
                ControladorPlayer.getInstancia().setVidas(3);
                ControladorPlayer.getInstancia().iniciarCronometro();
            }
        }
    }
}