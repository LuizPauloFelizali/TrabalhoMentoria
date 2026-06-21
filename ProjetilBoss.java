import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Projétil disparado pelo Boss final com sistema de mira inteligente.
 * 
 * Implementa IA avançada onde apenas 33% dos tiros são precisos,
 * enquanto 67% erram propositalmente por uma margem controlada.
 * Este sistema força o jogador a se mover constantemente e
 * adiciona profundidade tática ao combate.
 * 
 * Características:
 * - Dano: 1 ponto ao jogador
 * - Velocidade: 5 pixels/act
 * - Sistema: 33% tiros precisos, 67% tiros com erro controlado
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda 
 * @version 2.0.0 
 * @since 01.12.2025
 */
public class ProjetilBoss extends Projetil {
    
    /** Velocidade constante do projétil do Boss */
    public static final int VELOCIDADE = 5;
    
    /** Dano causado ao jogador */
    private static final int DANO = 1;
    
    /** Tamanho da sprite em pixels */
    private static final int TAMANHO_SPRITE = 15;
    
    /** Distância lateral do erro em pixels (quando o tiro erra) */
    private static final int DISTANCIA_ERRO = 30;
    
    /** Probabilidade de tiro preciso (1 em 3 = ~33%) */
    private static final int PROBABILIDADE_TIRO_PRECISO = 33;
    
    /** Flag indicando se este tiro específico é preciso */
    private boolean tiroPreciso;
    
    /** Coordenadas do alvo para configuração diferida */
    private int alvoX, alvoY;
    
    /**
     * Construtor do projétil do Boss com IA de mira.
     * 
     * Decide aleatoriamente se este tiro será preciso (33% chance)
     * ou se errará propositalmente (67% chance). Configura movimento
     * inicial na direção especificada.
     * 
     * @param dono Boss que disparou
     * @param direcao Direção cardeal aproximada (0-3)
     * @param alvoX Coordenada X do jogador alvo
     * @param alvoY Coordenada Y do jogador alvo
     */
    public ProjetilBoss(Actor dono, int direcao, int alvoX, int alvoY) {
        super(dono, VELOCIDADE, DANO);
        this.alvoX = alvoX;
        this.alvoY = alvoY;
        
        int chance = Greenfoot.getRandomNumber(100);
        tiroPreciso = (chance < PROBABILIDADE_TIRO_PRECISO);
        
        configurarMovimentoDirecao(direcao);
    }
    
    /**
     * Construtor alternativo para compatibilidade.
     * 
     * Mantido para código legado, usa direção fixa sem IA.
     * 
     * @param dono Boss que disparou
     * @param direcao Direção fixa do disparo (0-3)
     */
    public ProjetilBoss(Actor dono, int direcao) {
        super(dono, VELOCIDADE, DANO);
        configurarMovimentoDirecao(direcao);
        tiroPreciso = true;
        alvoX = -1; // Flag para indicar sem alvo específico
        alvoY = -1;
    }
    
    /**
     * Configura movimento final quando adicionado ao mundo.
     * 
     * Se tiver alvo específico, reconfigura movimento para
     * usar sistema preciso ou com erro. Caso contrário,
     * mantém direção fixa já configurada.
     * 
     * @param mundo Mundo ao qual o projétil foi adicionado
     */
    @Override
    protected void addedToWorld(World mundo) {
        super.addedToWorld(mundo);
        
        if (alvoX != -1 && alvoY != -1 && estaInicializado()) {
            if (tiroPreciso) {
                configurarMovimentoParaPonto(alvoX, alvoY);
            } else {
                configurarMovimentoErrandoAlvo(alvoX, alvoY, DISTANCIA_ERRO);
            }
        }
    }
    
    /**
     * Carrega a sprite específica do Boss.
     */
@Override
protected void carregarSprites() {
    setImage(criarProjetilCircular(10)); // Tamanho 10 pixels
}
    
    /**
     * Sobrescreve colisão com inimigos para projéteis do Boss.
     * 
     * Projéteis do Boss não atingem outros inimigos,
     * apenas o jogador. Isso previne "fogo amigo" acidental.
     */
    @Override
    protected void acertarInimigos() {
    }
    
    // === GETTERS ESPECÍFICOS ===
    
    /**
     * Indica se este projétil específico é um tiro preciso.
     * 
     * @return true se é tiro preciso, false se é tiro com erro
     */
    public boolean isTiroPreciso() {
        return tiroPreciso;
    }
    
    /**
     * Retorna a distância de erro configurada para tiros imprecisos.
     * 
     * @return Distância lateral do erro em pixels
     */
    public int getDistanciaErro() {
        return DISTANCIA_ERRO;
    }
}