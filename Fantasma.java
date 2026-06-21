import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa um fantasma inimigo no jogo.
 * 
 * Os fantasmas são inimigos que se movem aleatoriamente pela casa assombrada,
 * causando dano ao jogador quando colidem. Possuem sprites direcionais que
 * se atualizam conforme sua direção de movimento e mudam de direção ao
 * colidir com as paredes laterais do cenário. Diferente de outros inimigos,
 * fantasmas atravessam paredes internas mas respeitam os limites do mundo.
 * 
 * Características:
 * - Movimento aleatório em 8 direções principais (0°, 45°, 90°, 135°, etc)
 * - 6 sprites direcionais (incluindo diagonais para movimento mais fluido)
 * - Atravessa paredes internas (não verifica colisão com classe Parede)
 * - Muda direção ao atingir limites do mundo
 * - Evita repetir a mesma direção consecutivamente para movimento orgânico
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public class Fantasma extends Inimigo {
    /** Velocidade de movimento do fantasma em pixels por act */
    private static final double VELOCIDADE_FANTASMA = 1.5;

    /**
     * Construtor da classe Fantasma.
     * 
     * Inicializa o fantasma com velocidade padrão, carrega todas as sprites
     * direcionais, gera uma direção inicial aleatória e define a sprite
     * correspondente. O fantasma já começa em movimento.
     */
    public Fantasma() {
        super(VELOCIDADE_FANTASMA);
        carregarSprites();
        gerarDirecaoAleatoria();
        atualizarSprite();
    }

    /**
     * Define o comportamento do fantasma: movimento aleatório com mudança
     * de direção ao colidir com os limites do mundo.
     * 
     * Verifica continuamente se o fantasma atingiu alguma borda do mundo,
     * gerando nova direção aleatória quando isso ocorre. Não verifica
     * colisão com paredes internas, permitindo movimento livre pela casa.
     */
    @Override
    protected void comportamento() {
        if (estaNoLimiteDoMundo()) {
            gerarDirecaoAleatoria();
        }
    }

    /**
     * Carrega e prepara as 6 sprites direcionais do fantasma.
     * 
     * Carrega sprites para:
     * - 4 direções cardinais (direita, cima, esquerda, baixo)
     * - 4 direções diagonais (cima-direita, cima-esquerda, baixo-esquerda, baixo-direita)
     * 
     * Todas as sprites são redimensionadas para 80x80 pixels para
     * consistência visual com outros elementos do jogo.
     */
    @Override
    protected void carregarSprites() {
        sprites = new GreenfootImage[6];

        sprites[0] = new GreenfootImage("fantasma_direita.png");
        sprites[1] = new GreenfootImage("fantasma_cima_direita.png");
        sprites[2] = new GreenfootImage("fantasma_cima_esquerda.png");
        sprites[3] = new GreenfootImage("fantasma_esquerda.png");
        sprites[4] = new GreenfootImage("fantasma_baixo_esquerda.png");
        sprites[5] = new GreenfootImage("fantasma_baixo_direita.png");

        redimensionarSprites(80, 80);
    }

    /**
     * Determina qual sprite usar baseado nas componentes de movimento dx e dy.
     * 
     * Analisa a direção do movimento para selecionar a sprite apropriada:
     * - Índice 0: Movimento para direita (dx > 0, dy == 0)
     * - Índice 1: Movimento diagonal cima-direita (dx > 0, dy < 0)
     * - Índice 2: Movimento diagonal cima-esquerda (dx < 0, dy < 0)
     * - Índice 3: Movimento para esquerda (dx < 0, dy == 0)
     * - Índice 4: Movimento diagonal baixo-esquerda (dx < 0, dy > 0)
     * - Índice 5: Movimento diagonal baixo-direita (dx > 0, dy > 0)
     * 
     * Mantém a direção atual se o fantasma não estiver se movendo,
     * evitando flickering visual quando parado.
     * 
     * @return Índice da sprite (0-5) correspondente à direção do movimento
     */
    @Override
    protected int determinarIndiceSprite() {
        // Movimento horizontal puro
        if (dx > 0 && dy == 0) {
            return 0;  // Direita
        }
        if (dx < 0 && dy == 0) {
            return 3;  // Esquerda
        }

        // Movimentos diagonais
        if (dx > 0 && dy < 0) {
            return 1;   // Cima-direita
        }
        if (dx < 0 && dy < 0) {
            return 2;   // Cima-esquerda
        }
        if (dx < 0 && dy > 0) {
            return 4;   // Baixo-esquerda
        }
        if (dx > 0 && dy > 0) {
            return 5;   // Baixo-direita
        }

        // Mantém sprite atual se não está se movendo
        return direcaoAtual;
    }

    /**
     * Gera uma nova direção de movimento aleatória para o fantasma.
     * 
     * Seleciona aleatoriamente entre 8 direções principais espaçadas
     * em 45 graus (0°, 45°, 90°, 135°, 180°, 225°, 270°, 315°) e
     * calcula as componentes dx e dy correspondentes usando trigonometria.
     * 
     * Implementa lógica anti-repetição: continua gerando nova direção
     * até obter uma diferente da anterior, garantindo movimento mais
     * orgânico e imprevisível. Isso evita que o fantasma fique "preso"
     * oscilando na mesma direção.
     */
    private void gerarDirecaoAleatoria() {
        int antigoDx = (int)dx;
        int antigoDy = (int)dy;

        // 8 direções principais espaçadas em 45 graus
        int[] angulosPossiveis = {0, 45, 90, 135, 180, 225, 270, 315};

        // Gera nova direção até ser diferente da anterior
        do {
            int anguloGraus = angulosPossiveis[Greenfoot.getRandomNumber(8)];
            calcularMovimentoPorAngulo(anguloGraus, velocidade);
        } while ((int)dx == antigoDx && (int)dy == antigoDy);
    }
}