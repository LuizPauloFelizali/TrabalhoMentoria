import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela inicial/menu principal do jogo.
 * 
 * Esta classe é o primeiro mundo exibido quando o jogo é iniciado.
 * Apresenta a arte do jogo e um botão para o jogador ir para a batalha final.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class TelaSaindoVila extends Cutscene {
    private BotaoStart start;
    
    /**
     * Construtor da classe TelaSaindoVila.
     * 
     * Cria o mundo inicial utilizando a classe-mãe 'Cutscene',
     * configura o volume do áudio e prepara a interface visual
     * com a tela de abertura e botão de início.
     */
    public TelaSaindoVila() {    
        super();
        configurarFundo("tela_saindo_da_vila.png");
        tocarMusica("pre_batalha.wav", 20);
        preparar();
    }

    /**
     * Prepara a interface visual da tela inicial.
     * 
     * Adiciona o botão que permite ao 
     * jogador iniciar o jogo.
     */
    private void preparar() {
        start = new BotaoStart();
        addObject(start, 910, 580);
    }

    /**
     * Processa cliques no botão da tela.
     * Sobrescreve o método da classe-mãe 'Cutscene'.
     */
    @Override
    protected void processarBotoes() {
        if (Greenfoot.mouseClicked(start)) {
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new MapaFaseTres());
        }
    }
}