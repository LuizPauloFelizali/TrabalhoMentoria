import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o Boss final do jogo (Sequestrador Armado).
 * 
 * Herda de Inimigo para reutilizar sistema de movimento, sprites direcionais
 * e detecção do jogador. Adiciona sistema de vida e ataques com projéteis.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.1.0 
 * @since 01.12.2025
 */
public class Boss extends Inimigo {

    // === CONSTANTES DO BOSS ===

    /** Velocidade de movimento do boss (constante) */
    private static final double VELOCIDADE_BOSS = 1.3;

    /** Vida máxima do boss */
    private static final int VIDA_MAXIMA = 50;
    
    /** Cooldown para transição após morte */
    private static final int TEMPO_COOLDOWN = 120;

    /** Cooldown entre tiros em acts (aproximadamente 1,66 segundos a 60 FPS) */
    private static final int COOLDOWN_TIRO = 100;

    /** Distância ideal para atirar (mantém esta distância do jogador) */
    private static final int DISTANCIA_IDEAL_TIRO = 200;

    /** Tolerância para distância ideal (+/- 50 pixels) */
    private static final int TOLERANCIA_DISTANCIA = 50;

    /** Tamanho das sprites do boss em pixels */
    private static final int TAMANHO_SPRITE_BOSS = 90;

    // === ESTADO DO BOSS ===

    /** Vida atual do boss */
    private int vida;

    /** Contador de cooldown para tiro */
    private int cooldownTiro;
    
    /** Contador de cooldown para morte/transição */
    private int cooldownMorte;
    
    /** Flag que indica se o boss está morto */
    private boolean morto;

    /** Flag que indica se está perseguindo o jogador */
    private boolean perseguindo;

    /** Flag que indica se está em modo de ataque (atirando) */
    private boolean modoAtaque;

    /**
     * Construtor da classe Boss.
     * 
     * Inicializa boss com vida máxima, velocidade própria e carrega sprites.
     */
    public Boss() {
        super(VELOCIDADE_BOSS); // Velocidade específica do Boss
        vida = VIDA_MAXIMA;
        cooldownTiro = COOLDOWN_TIRO / 2; // Começa com meio cooldown
        cooldownMorte = 0;
        morto = false;
        perseguindo = false;
        modoAtaque = false;
        carregarSprites();
        atualizarSprite();
    }
    
    /**
     * Método act principal do boss.
     * Gerencia cooldown de morte e comportamento normal.
     */
    @Override
    public void act() {
        if (morto) {
            // Boss está morto, conta o cooldown
            cooldownMorte++;
            
            if (cooldownMorte >= TEMPO_COOLDOWN) {
                // Cooldown terminou, transiciona para tela de vitória
                transicionarParaVitoria();
            }
            return;
        }
        
        // Comportamento normal do boss
        super.act();
    }

    /**
     * Define o comportamento principal do boss.
     * 
     * Boss sempre tenta localizar e atacar o jogador.
     * Não possui sistema de patrulha como outros inimigos.
     */
    @Override
    protected void comportamento() {
        // Atualiza cooldown de tiro
        atualizarCooldownTiro();

        // Localiza jogador se necessário
        if (alvo == null) {
            localizarAlvo();
            return;
        }

        // Verifica se pode ver o jogador
        boolean podeVerJogador = !haParedeEntre(alvo);

        if (podeVerJogador) {
            // Calcula distância até o jogador
            int distancia = calcularDistancia(alvo);

            // Toma decisão baseada na distância
            tomarDecisaoCombate(distancia);

            // Tenta atirar se tiver linha de visão
            tentarAtirar();
        } else {
            // Não vê jogador, para de perseguir
            if (perseguindo) {
                pararPerseguicao();
            }
            pararMovimento();
        }
    }

    /**
     * Atualiza o cooldown do tiro.
     */
    private void atualizarCooldownTiro() {
        if (cooldownTiro > 0) {
            cooldownTiro--;
        }
    }

    /**
     * Toma decisão de combate baseada na distância do jogador.
     * 
     * @param distancia Distância atual até o jogador
     */
    private void tomarDecisaoCombate(int distancia) {
        // Define limites de distância
        int distanciaMinima = DISTANCIA_IDEAL_TIRO - TOLERANCIA_DISTANCIA;
        int distanciaMaxima = DISTANCIA_IDEAL_TIRO + TOLERANCIA_DISTANCIA;

        if (distancia > distanciaMaxima) {
            // Muito longe: persegue
            iniciarPerseguicao();
            calcularMovimentoPara(alvo, velocidade);
            modoAtaque = false;
        } else if (distancia >= distanciaMinima && distancia <= distanciaMaxima) {
            // Distância ideal: mantém distância e atira
            iniciarPerseguicao();
            pararMovimento();
            modoAtaque = true;
        } else if (distancia < distanciaMinima) {
            // Muito perto: recua
            iniciarPerseguicao();
            recuarDoJogador();
            modoAtaque = true;
        }
    }

    /**
     * Recua do jogador (move-se na direção oposta).
     */
    private void recuarDoJogador() {
        double angulo = Math.atan2(alvo.getY() - getY(), alvo.getX() - getX());
        dx = -Math.cos(angulo) * velocidade;
        dy = -Math.sin(angulo) * velocidade;
    }

    /**
     * Tenta atirar no jogador, respeitando cooldown e linha de visão.
     */
    private void tentarAtirar() {
        // Verifica condições para atirar
        if (cooldownTiro > 0 || alvo == null || haParedeEntre(alvo)) {
            return;
        }

        // Determina direção do tiro baseada na direção atual do boss
        int direcaoTiro = determinarIndiceSprite();

        // Cria e posiciona projétil
        criarProjetil(direcaoTiro);
        ControladorAudio.efeitosSonoros("boss_tiro.wav", 60);

        // Reseta cooldown
        cooldownTiro = COOLDOWN_TIRO;
    }

    /**
     * Cria e dispara um projétil com IA de mira melhorada.
     * 
     * Usa o sistema de ProjetilBoss que decide aleatoriamente:
     * - 33% dos tiros: precisos (direção exata ao jogador)
     * - 67% dos tiros: com erro (passam a 40 pixels do jogador)
     * 
     * @param direcao Direção cardeal aproximada para posicionamento
     */
    private void criarProjetil(int direcao) {
        if (getWorld() == null) return;
        if (alvo == null) return;

        // Cria projétil que irá na direção do jogador
        ProjetilBoss projetil = new ProjetilBoss(this, direcao, alvo.getX(), alvo.getY());

        // Posiciona à frente do Boss baseado na direção
        int offsetX = 0, offsetY = 0;
        int offsetDistancia = 30;
        switch (direcao) {
            case 0: 
                offsetY = -offsetDistancia; // Cima
                break; 
            case 1: 
                offsetX = offsetDistancia;  // Direita
                break; 
            case 2: 
                offsetY = offsetDistancia;  // Baixo
                break; 
            case 3: 
                offsetX = -offsetDistancia; // Esquerda
                break; 
        }

        getWorld().addObject(projetil, getX() + offsetX, getY() + offsetY);
        cooldownTiro = COOLDOWN_TIRO;
    }

    /**
     * Carrega as sprites direcionais do boss.
     * 
     * Se os arquivos não existirem, o Greenfoot mostrará erro claro.
     * Não há fallback automático para garantir que você crie as sprites.
     */
    @Override
    protected void carregarSprites() {
        sprites = new GreenfootImage[4];

        // Carrega as 4 sprites direcionais do boss
        sprites[0] = new GreenfootImage("boss_cima.png");
        sprites[1] = new GreenfootImage("boss_direita.png");
        sprites[2] = new GreenfootImage("boss_baixo.png");
        sprites[3] = new GreenfootImage("boss_esquerda.png");

        // Redimensiona para tamanho padrão
        redimensionarSprites(TAMANHO_SPRITE_BOSS, TAMANHO_SPRITE_BOSS);
    }

    /**
     * Determina qual sprite usar baseado na direção do movimento.
     * 
     * Prioriza direção horizontal para animações mais naturais.
     * 
     * @return Índice da sprite correspondente à direção
     */
    @Override
    protected int determinarIndiceSprite() {
        // Se parado, mantém sprite atual
        if (dx == 0 && dy == 0) {
            return direcaoAtual;
        }

        // Determina direção predominante
        boolean movimentoHorizontalPredominante = Math.abs(dx) > Math.abs(dy);

        if (movimentoHorizontalPredominante) {
            // Movimento horizontal predominante
            if (dx > 0) {
                return 1; // Direita
            } else {
                return 3; // Esquerda
            }
        } else {
            // Movimento vertical predominante
            if (dy > 0) {
                return 2; // Baixo
            } else {
                return 0; // Cima
            }
        }
    }

    // === SISTEMA DE PERSEGUIÇÃO ===

    /**
     * Inicia a perseguição ao jogador.
     */
    private void iniciarPerseguicao() {
        if (!perseguindo) {
            perseguindo = true;
            // Toca música especial do boss
            // ControladorAudio.tocarMusica("perseguicao.wav");
        }
    }

    /**
     * Para a perseguição ao jogador.
     */
    private void pararPerseguicao() {
        perseguindo = false;
    }

    /**
     * Verifica se o boss está perseguindo o jogador.
     * 
     * @return true se está perseguindo, false caso contrário
     */
    public boolean estaPerseguindo() {
        return perseguindo;
    }

    /**
     * Verifica se o boss está em modo de ataque (atirando).
     * 
     * @return true se está atacando, false caso contrário
     */
    public boolean estaAtacando() {
        return modoAtaque;
    }

    // === SISTEMA DE VIDA E DANO ===

    /**
     * Aplica dano ao boss.
     * 
     * @param dano Quantidade de dano a ser aplicada
     */
    public void receberDano(int dano) {
        vida -= dano;

        if (vida <= 0) {
            morrer();
        }
    }

    /**
     * Executa sequência de morte do boss.
     * Inicia cooldown para transição.
     */
    private void morrer() {
        if (morto) return; // Evita chamar múltiplas vezes
        
        morto = true;
        cooldownMorte = 0;
        
        // Para o cronômetro do jogo
        ControladorPlayer.getInstancia().pararCronometro();
    
    }
    
    /**
     * Transiciona para a tela de vitória.
     * Chamado após o cooldown de morte terminar.
     */
    private void transicionarParaVitoria() {
        Greenfoot.setWorld(new TelaVitoria());
    }

    // === GETTERS PARA HUD/INTERFACE ===

    /**
     * Retorna a vida atual do boss.
     * 
     * @return Vida atual
     */
    public int getVidaAtual() {
        return vida;
    }

    /**
     * Retorna a vida máxima do boss.
     * 
     * @return Vida máxima
     */
    public int getVidaMaxima() {
        return VIDA_MAXIMA;
    }

    /**
     * Retorna a porcentagem de vida do boss (0-100).
     * 
     * @return Porcentagem de vida
     */
    public int getPorcentagemVida() {
        return (vida * 100) / VIDA_MAXIMA;
    }

    /**
     * Verifica se o boss está vivo.
     * 
     * @return true se o boss ainda está vivo
     */
    public boolean estaVivo() {
        return vida > 0 && !morto;
    }

    /**
     * Retorna o tempo restante para o próximo tiro.
     * 
     * @return Acts restantes no cooldown
     */
    public int getCooldownTiro() {
        return cooldownTiro;
    }

    /**
     * Retorna o cooldown máximo entre tiros.
     * 
     * @return Cooldown máximo em acts
     */
    public int getCooldownTiroMaximo() {
        return COOLDOWN_TIRO;
    }
}