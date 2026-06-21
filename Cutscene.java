import greenfoot.*;

/**
 * Classe base abstrata para todas as telas do jogo FOX³.
 * 
 * Centraliza comportamentos comuns: configuração de fundo, áudio,
 * controle de botões e navegação entre telas.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 3.0.0 
 * @since 02.12.2025
 */
public abstract class Cutscene extends World {
    
    /** Sistema de mensagens para feedback ao jogador */
    protected Mensagem mensagem;

    
    /** Dimensões padrão das telas */
    protected static final int LARGURA_PADRAO = 1080;
    protected static final int ALTURA_PADRAO = 700;
    
    /**
     * Construtor base para telas com dimensões padrão.
     */
    public Cutscene() {
        super(LARGURA_PADRAO, ALTURA_PADRAO, 1);
        this.mensagem = new Mensagem(this);
    }
    
    /**
     * Construtor base para telas com dimensões customizadas.
     */
    public Cutscene(int largura, int altura) {
        super(largura, altura, 1);
        this.mensagem = new Mensagem(this);
    }
    
    /**
     * Configura o fundo da tela com a imagem especificada.
     * 
     * @param nomeImagem Nome do arquivo de imagem no projeto
     */
    protected void configurarFundo(String nomeImagem) {
        GreenfootImage fundo = new GreenfootImage(nomeImagem);
        fundo.scale(getWidth(), getHeight());
        setBackground(fundo);
    }
    
    /**
     * Toca uma música com volume customizado.
     * 
     * @param nomeMusica Nome do arquivo de música
     * @param volume Volume desejado (0-100)
     */
    protected void tocarMusica(String nomeMusica, int volume) {
        ControladorAudio.tocarMusica(nomeMusica);
        ControladorAudio.setVolume(volume);
    }
    
    /**
     * Processa os botões pressionados, as sublclasses,
     * se necessário, devem sobreeescrever.
     */
    protected void processarBotoes() {
        // Implementação específica nas subclasses
    }
    
    /**
     * Porcessa as teclas pressionadas, as subclasses,
     * se necessário, devem sobreescrever.
     */
    protected void processarTeclas() {
        // Implementação específica nas subclasses
    }
    
    /**
     * Método act() padrão para todas as telas.
     */
    public void act() {
        processarBotoes();
        processarTeclas();
        mensagem.atualizar();
    }
}