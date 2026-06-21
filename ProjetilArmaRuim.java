import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Projétil da arma básica do jogador.
 * 
 * Representa o disparo padrão do jogador antes de obter upgrades.
 * Caracteriza-se por dano baixo e velocidade média, seguindo
 * precisamente a direção do cursor do mouse.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda 
 * @version 1.2.0 
 * @since 01.12.2025
 */
public class ProjetilArmaRuim extends Projetil {

    /** Velocidade constante deste tipo de projétil */
    private static final int VELOCIDADE = 6;

    /** Dano constante causado por este projétil */
    private static final int DANO = 1;
    
    /** Cadencia da arma (0,75 tiros por segundo) */
    private static final int CADENCIA = 80;

    /** Tamanho da sprite em pixels */
    private static final int TAMANHO_SPRITE = 8;

    /** Coordenadas de destino para configuração diferida */
    private int destinoX, destinoY;

    /**
     * Construtor para projétil direcionado pelo mouse.
     * 
     * Armazena as coordenadas do cursor para configuração posterior.
     * O movimento será configurado em addedToWorld().
     * 
     * @param dono Jogador que disparou
     * @param mouseX Coordenada X do cursor do mouse
     * @param mouseY Coordenada Y do cursor do mouse
     */
    public ProjetilArmaRuim(Player dono, int mouseX, int mouseY) {
        super(dono, VELOCIDADE, DANO);
        this.destinoX = mouseX;
        this.destinoY = mouseY;
    }

    /**
     * Construtor alternativo para direção fixa.
     * 
     * Mantido para compatibilidade com sistemas antigos.
     * Configura movimento imediatamente (direção cardeal).
     * 
     * @param dono Jogador que disparou
     * @param direcao Direção fixa do disparo (0-3)
     */
    public ProjetilArmaRuim(Player dono, int direcao) {
        super(dono, VELOCIDADE, DANO);
        configurarMovimentoDirecao(direcao);
        destinoX = -1; // Flag para direção fixa
        destinoY = -1;
    }

    /**
     * Configura movimento final quando adicionado ao mundo.
     * 
     * Se foi construído com coordenadas de mouse, configura
     * movimento direcionado ao ponto. Caso contrário, mantém
     * direção fixa já configurada.
     * 
     * @param mundo Mundo ao qual o projétil foi adicionado
     */
    @Override
    protected void addedToWorld(World mundo) {
        super.addedToWorld(mundo);

        configurarMovimentoPorRotacao();
    }

    /**
     * Carrega a sprite específica da arma ruim.
     * 
     * REQUER arquivo "projetil_ruim.png" no diretório de imagens.
     * Redimensiona para tamanho padrão (8x8 pixels).
     */
    @Override
    protected void carregarSprites() {
        setImage(criarProjetilCircular(10)); // Tamanho 10 pixels
    }
    
    /**
     * Getter para o cooldown da cadencia.
     */
    public int getCooldown() {
        return CADENCIA;
    }
}