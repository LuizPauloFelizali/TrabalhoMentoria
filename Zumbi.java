import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa um zumbi inimigo na Fase 2 do jogo.
 * 
 * Os zumbis alternam entre dois comportamentos: patrulha aleatória quando
 * não detectam o jogador, e perseguição lenta e implacável quando o jogador
 * entra em seu campo de visão. Diferente de outros inimigos, zumbis causam
 * morte instantânea ao tocar o jogador, tornando-os extremamente perigosos
 * apesar de sua lentidão.
 * 
 * Características:
 * - Movimento aleatório em 8 direções durante patrulha
 * - Perseguição ao jogador quando detectado (raio de 150 pixels)
 * - Visão obstruída por paredes (não vê através de obstáculos)
 * - Velocidade lenta (0.5 px/act) mas mortal ao toque
 * - 4 sprites direcionais para animação natural
 * - Respeita colisões com paredes e pedras
 * - Mata jogador instantaneamente ao colidir
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.1
 * @since 01.12.2025
 */
public class Zumbi extends Inimigo {

    // === COMPORTAMENTO ===

    /** Velocidade de movimento do zumbi (lenta e constante) */
    private static final double VELOCIDADE_ZUMBI = 1.0;

    /** Raio de detecção visual do jogador (menor que Sequestrador) */
    private static final int RAIO_VISAO = 150;

    /** 
     * Raio no qual o zumbi perde o alvo e volta a patrulhar.
     * Maior que RAIO_VISAO para evitar oscilação entre estados.
     */
    private static final int RAIO_PERDA_ALVO = 200;

    /** Tempo em acts até mudar de direção durante patrulha (90 acts ≈ 1.5 segundos) */
    private static final int TEMPO_MUDANCA_DIRECAO = 90;

    /** Tamanho das sprites do zumbi em pixels */
    private static final int TAMANHO_SPRITE_ZUMBI = 60;

    // === ESTADO ===

    /** Flag que indica se o zumbi está atualmente perseguindo o jogador */
    private boolean perseguindo = false;

    /** Contador para controlar mudanças automáticas de direção durante patrulha */
    private int contadorMudanca;

    /**
     * Construtor da classe Zumbi.
     * 
     * Inicializa o zumbi com velocidade lenta, carrega as sprites
     * direcionais, escolhe uma direção inicial aleatória e prepara
     * o contador de mudança de direção.
     */
    public Zumbi() {
        super(VELOCIDADE_ZUMBI);
        contadorMudanca = 0;
        carregarSprites();
        escolherDirecaoAleatoria();
        atualizarSprite();
    }

    /**
     * Define o comportamento do zumbi: perseguição ou patrulha aleatória.
     * 
     * Executa a lógica  do zumbi:
     * 1. Detecta a presença do jogador (distância e linha de visão)
     * 2. Se perseguindo: Move em direção ao jogador com velocidade lenta
     * 3. Se patrulhando: Move aleatoriamente, mudando direção periodicamente
     * 
     * A transição entre estados é gerenciada automaticamente pelos
     * métodos detectarPlayer(), iniciarPerseguicao() e finalizarPerseguicao().
     */
    @Override
    protected void comportamento() {
        detectarPlayer();

        if (perseguindo && alvo != null) {
            perseguirPlayer();
        } else {
            patrulharAleatoriamente();
        }

        matarPlayerAoTocar();
    }

    /**
     * Implementa a lógica de movimentação do zumbi.
     * 
     * Utilizando a movimentação da classe base, em partes.
     */
    @Override
    protected void mover() {
        int antigoX = getX();
        int antigoY = getY();
        super.mover();

        // Verifica colisão com paredes normais e pedras
        if (isTouching(Parede.class) || verificarColisaoComPedras()) {
            // Se colidiu, volta para posição anterior
            setLocation(antigoX, antigoY);
            // Se está patrulhando, escolhe nova direção
            if (!perseguindo) {
                escolherDirecaoAleatoria();
                contadorMudanca = 0;
            } else {
                // Se está perseguindo e colidiu, para
                pararMovimento();
            }
        }
    }

    /**
     * Verifica colisão circular com pedras próximas.
     * 
     * @return true se está colidindo com alguma pedra, false caso contrário
     */
    private boolean verificarColisaoComPedras() {
        java.util.List<Pedra> pedras = getIntersectingObjects(Pedra.class);

        if (pedras.isEmpty()) {
            return false;
        }

        // Verifica se realmente está dentro da hitbox circular de alguma pedra
        for (Pedra pedra : pedras) {
            if (pedra.pontoEstaDentro(getX(), getY())) {
                return true;
            }
        }

        return false;
    }

    /**
     * Carrega e redimensiona as 4 sprites direcionais do zumbi.
     * 
     * Carrega sprites para as 4 direções cardinais:
     * - Índice 0: Cima
     * - Índice 1: Direita
     * - Índice 2: Baixo
     * - Índice 3: Esquerda
     * 
     * Todas as sprites são redimensionadas para 60x60 pixels,
     * menor que outros inimigos para representar ameaça diferente.
     */
    @Override
    protected void carregarSprites() {
        sprites = new GreenfootImage[4];
        sprites[0] = new GreenfootImage("zumbi_cima.png");
        sprites[1] = new GreenfootImage("zumbi_direita.png");
        sprites[2] = new GreenfootImage("zumbi_baixo.png");
        sprites[3] = new GreenfootImage("zumbi_esquerda.png");

        redimensionarSprites(TAMANHO_SPRITE_ZUMBI, TAMANHO_SPRITE_ZUMBI);
    }

    /**
     * Determina qual sprite usar baseado na direção do movimento.
     * 
     * Prioriza movimento horizontal sobre vertical quando ambos estão
     * presentes, criando animação mais natural em movimentos diagonais.
     * Mantém a última direção quando parado para evitar flickering.
     * 
     * Lógica com if/else:
     * - Se parado (dx=0, dy=0): Mantém sprite anterior
     * - Se movimento horizontal predomina: Usa sprite direita (1) ou esquerda (3)
     * - Se movimento vertical predomina: Usa sprite baixo (2) ou cima (0)
     * 
     * @return Índice da sprite (0-3) correspondente à direção
     */
    @Override
    protected int determinarIndiceSprite() {
        // Se não está se movendo, mantém sprite atual
        if (dx == 0 && dy == 0) {
            return direcaoAtual;
        }

        // Verifica se movimento horizontal é predominante
        boolean movimentoHorizontalPredominante = Math.abs(dx) > Math.abs(dy);

        if (movimentoHorizontalPredominante) {
            // Movimento horizontal
            if (dx > 0) {
                return 1; // Direita
            } else {
                return 3; // Esquerda
            }
        } else {
            // Movimento vertical
            if (dy > 0) {
                return 2; // Baixo
            } else {
                return 0; // Cima
            }
        }
    }

    // === DETECÇÃO ===

    /**
     * Detecta a presença do jogador e gerencia transições de estado.
     * 
     * Verifica continuamente:
     * 1. Se o jogador está visível (sem paredes bloqueando)
     * 2. Distância até o jogador
     * 3. Se deve iniciar ou finalizar perseguição baseado nos raios definidos
     * 
     * Transições de estado:
     * - Inicia perseguição: Jogador visível E distância < RAIO_VISAO (150px)
     * - Finaliza perseguição: Jogador invisível OU distância > RAIO_PERDA_ALVO (200px)
     * 
     * O raio de perda é maior que raio de visão para criar hysteresis,
     * evitando oscilação rápida entre estados.
     */
    private void detectarPlayer() {
        if (alvo == null || haParedeEntre(alvo)) {
            if (perseguindo) {
                finalizarPerseguicao();
            }
            return;
        }

        int distancia = calcularDistancia(alvo);

        if (distancia < RAIO_VISAO && !perseguindo) {
            iniciarPerseguicao();
        } else if (distancia > RAIO_PERDA_ALVO && perseguindo) {
            finalizarPerseguicao();
        }
    }

    // === PERSEGUIÇÃO ===

    /**
     * Inicia o estado de perseguição do zumbi.
     * 
     * Ativa a flag de perseguição. Diferente do Sequestrador, o zumbi
     * não altera a música - ele é uma ameaça mais silenciosa e persistente.
     */
    private void iniciarPerseguicao() {
        perseguindo = true;
    }

    /**
     * Finaliza o estado de perseguição do zumbi.
     * 
     * Desativa a flag de perseguição e retorna ao modo de patrulha aleatória.
     * O zumbi continuará se movendo na última direção até que o contador
     * de patrulha force uma nova escolha de direção.
     */
    private void finalizarPerseguicao() {
        perseguindo = false;
    }

    /**
     * Executa a perseguição ativa ao jogador.
     * 
     * Move o zumbi em linha reta em direção ao jogador usando velocidade
     * lenta (VELOCIDADE_ZUMBI). Se perder a linha de visão (parede bloqueou),
     * finaliza a perseguição imediatamente e para o movimento.
     */
    private void perseguirPlayer() {
        if (haParedeEntre(alvo)) {
            finalizarPerseguicao();
            pararMovimento();
            return;
        }

        calcularMovimentoPara(alvo, VELOCIDADE_ZUMBI);
    }

    /**
     * Verifica se o zumbi está atualmente em estado de perseguição.
     * 
     * Útil para outras classes verificarem o estado do zumbi.
     * 
     * @return true se está perseguindo o jogador, false se está patrulhando
     */
    public boolean estaPerseguindo() {
        return perseguindo;
    }

    // === PATRULHA ===

    /**
     * Executa o comportamento de patrulha aleatória.
     * 
     * Incrementa o contador de mudança a cada act e, quando atinge o tempo
     * definido (30 acts ≈ 0.5 segundos), escolhe uma nova direção aleatória.
     * Isso cria movimento orgânico e imprevisível quando não está perseguindo.
     */
    private void patrulharAleatoriamente() {
        contadorMudanca++;

        if (contadorMudanca >= TEMPO_MUDANCA_DIRECAO) {
            escolherDirecaoAleatoria();
            contadorMudanca = 0;
        }
    }

    /**
     * Escolhe uma direção aleatória e NORMALIZA para velocidade constante.
     * 
     * Inclui movimentos cardinais e diagonais, mas agora normaliza o vetor
     * para que a velocidade seja a mesma em todas as direções (como o Sequestrador).
     * Isso corrige o problema de velocidade maior nas diagonais.
     */
    private void escolherDirecaoAleatoria() {
        int escolha = Greenfoot.getRandomNumber(8);

        double novoDx = 0;
        double novoDy = 0;

        if (escolha == 0) {
            novoDx = 0;  novoDy = -1;    // Cima
        } else if (escolha == 1) {
            novoDx = 1;  novoDy = -1;    // Cima-Direita
        } else if (escolha == 2) {
            novoDx = 1;  novoDy = 0;     // Direita
        } else if (escolha == 3) {
            novoDx = 1;  novoDy = 1;     // Baixo-Direita
        } else if (escolha == 4) {
            novoDx = 0;  novoDy = 1;     // Baixo
        } else if (escolha == 5) {
            novoDx = -1; novoDy = 1;     // Baixo-Esquerda
        } else if (escolha == 6) {
            novoDx = -1; novoDy = 0;     // Esquerda
        } else {
            novoDx = -1; novoDy = -1;    // Cima-Esquerda
        }

        // NORMALIZAÇÃO para velocidade constante
        double magnitude = Math.sqrt(novoDx * novoDx + novoDy * novoDy);
        if (magnitude > 0) {
            dx = (novoDx / magnitude) * velocidade;
            dy = (novoDy / magnitude) * velocidade;
        }
    }

    // === INTERAÇÕES ===

    /**
     * Verifica colisão com o jogador e causa morte instantânea.
     * 
     * Usa o sistema de hitbox circular do jogador para detecção precisa.
     * Diferente de outros inimigos que causam dano, o zumbi mata o jogador
     * instantaneamente ao tocar, zerando suas vidas e acionando o game over.
     * Isso torna os zumbis extremamente perigosos apesar de sua lentidão.
     */
    private void matarPlayerAoTocar() {
        if (estaColidindoComPlayer()) {
            if (alvo != null) {
                ControladorPlayer.getInstancia().setVidas(0);
                ControladorAudio.efeitosSonoros("sofrer_dano.wav");

                World mundoAtual = getWorld();
                Greenfoot.setWorld(new TelaGameover(mundoAtual));
            }
        }
    }

    /**
     * Remove o zumbi do cenário, ao ser baleado pelo player.
     */
    public void receberDano() {
        getWorld().removeObject(this);
    }
}