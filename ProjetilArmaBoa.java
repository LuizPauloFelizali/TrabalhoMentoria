import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Projétil da arma melhorada do jogador.
 * 
 * Representa o disparo do jogador após obter upgrade de arma.
 * Oferece dano dobrado e maior velocidade em comparação com
 * a arma básica, mantendo a precisão de rastreamento do mouse.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.2.0 
 * @since 01.12.2025
 */
public class ProjetilArmaBoa extends Projetil {

    /** Velocidade constante deste tipo de projétil */
    private static final int VELOCIDADE = 12;

    /** Dano constante causado por este projétil */
    private static final int DANO = 2;
    
    /** Cadencia da arma (0,85 tiros por segundo) */
    private static final int CADENCIA = 70;

    /** Tamanho da sprite em pixels */
    private static final int TAMANHO_SPRITE = 12;

    /** Coordenadas de destino para configuração diferida */
    private int destinoX, destinoY;

    /**
     * Construtor para projétil direcionado pelo mouse.
     * 
     * @param dono Jogador que disparou
     * @param mouseX Coordenada X do cursor do mouse
     * @param mouseY Coordenada Y do cursor do mouse
     */
    public ProjetilArmaBoa(Player dono, int mouseX, int mouseY) {
        super(dono, VELOCIDADE, DANO);
        this.destinoX = mouseX;
        this.destinoY = mouseY;
    }

    /**
     * Construtor alternativo para direção fixa.
     * 
     * @param dono Jogador que disparou
     * @param direcao Direção fixa do disparo (0-3)
     */
    public ProjetilArmaBoa(Player dono, int direcao) {
        super(dono, VELOCIDADE, DANO);
        configurarMovimentoDirecao(direcao);
        destinoX = -1;
        destinoY = -1;
    }

    /**
     * Configura movimento final quando adicionado ao mundo.
     * 
     * @param mundo Mundo ao qual o projétil foi adicionado
     */
    @Override
    protected void addedToWorld(World mundo) {
        super.addedToWorld(mundo);

        configurarMovimentoPorRotacao();
    }

    /**
     * Carrega a sprite específica da arma boa.
     * 
     * REQUER arquivo "projetil_bom.png" no diretório de imagens.
     * Redimensiona para tamanho padrão (12x12 pixels).
     */
    @Override
    protected void carregarSprites() {
        setImage(criarProjetilCircular(10));
    }
    
    /**
     * Getter para o cooldown da cadencia.
     */
    public int getCooldown() {
        return CADENCIA;
    }
}