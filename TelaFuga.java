import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a tela de vitória do jogo.
 * 
 * Esta classe é exibida quando o jogador consegue escapar da casa assombrada
 * com sucesso. Mostra uma tela de congratulações e reproduz uma música de
 * celebração. O jogador pode retornar ao menu principal através do botão.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class TelaFuga extends Cutscene {
    private BotaoGetBack getback;
    private BotaoFaseDois faseDois;
    
    /**
     * Construtor da classe TelaFuga.
     * 
     * Cria o mundo de vitória utilizando a classe base 'Cuscene',
     * inicia a reprodução da música de celebração com volume customizado
     * e prepara a interface visual com a tela de sucesso e botões.
     */
    public TelaFuga() {    
        super(); 
        
        tocarMusica("audio_fuga.wav", 20);
        
        preparar();
    }
    
    /**
     * Prepara a interface visual da tela de vitória.
     * 
     * Configura o fundo com a imagem de sucesso e adiciona os botões
     * que permitem ao jogador retornar ao menu principal ou avançar
     * para a próxima fase.
     */
    private void preparar() {
        configurarFundo("tela_escapou.png");
        
        getback = new BotaoGetBack();
        addObject(getback, 205, 615);
        
        faseDois = new BotaoFaseDois();
        addObject(faseDois, 895, 615);
    }
    
    /**
     * Processa cliques nos botões da tela.
     * Sobrescreve o método da classe-mãe 'Cutscene'.
     */
    @Override
    protected void processarBotoes() {
        if (Greenfoot.mouseClicked(getback)) {
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new TelaStart());
        }
        if (Greenfoot.mouseClicked(faseDois)) {
            ControladorAudio.pararMusica();
            Greenfoot.setWorld(new TelaInstrucoesFaseDois());
        }
    }
}