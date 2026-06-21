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
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class TelaPicada extends Cutscene {
    private BotaoStart start;
    
    /**
     * Construtor da classe TelaPicada.
     * 
     * Cria o mundo inicial utilizando a classe-mãe 'Cutscene',
     * configura o volume do áudio e prepara a interface visual
     * com a tela de abertura e botão de início.
     */
    public TelaPicada() {    
        super();
        configurarFundo("tela_picada.png");
        tocarMusica("fase_dois.wav", 20);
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
        addObject(start, 540, 100);
    }

    /**
     * Processa cliques no botão da tela.
     * Sobrescreve o método da classe-mãe 'Cutscene'.
     */
    @Override
    protected void processarBotoes() {
        if (Greenfoot.mouseClicked(start)) {
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new MapaFaseDois());
        }
    }
}