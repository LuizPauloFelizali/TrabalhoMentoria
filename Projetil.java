import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe abstrata base para todos os projéteis no jogo.
 * 
 * Fornece funcionalidades comuns a todos os projéteis incluindo:
 * - Sistema de movimento baseado em componentes dx/dy
 * - Rotaçao visual automática na direção do movimento
 * - Detecção e processamento de colisões
 * - Remoção automática ao sair dos limites do mundo
 * - Prevenção de erro "Actor not in world" com inicialização segura
 * 
 * Subclasses devem implementar:
 * - carregarSprites(): Carregamento da imagem específica do projétil
 * 
 * Sistema de inicialização segura:
 * 1. Construtor: Carrega sprites e armazena imagem original
 * 2. addedToWorld(): Marca projétil como pronto para usar getX()/getY()
 * 3. act(): Move, rotaciona e verifica colisões apenas se inicializado
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda 
 * @version 2.4.0 
 * @since 02.12.2025
 */
public abstract class Projetil extends Actor {

    // === ATRIBUTOS PROTEGIDOS ===

    /** Ator que disparou este projétil (Player, Boss, etc.) */
    protected Actor dono;

    /** Velocidade de movimento em pixels por act */
    protected int velocidade;

    /** Quantidade de dano causado ao atingir alvo */
    protected int dano;

    /** Componente horizontal do movimento (precisão decimal) */
    protected double dx;

    /** Componente vertical do movimento (precisão decimal) */
    protected double dy;

    /** Flag que indica se o projétil já foi adicionado ao mundo */
    private boolean inicializado = false;

    /** Ângulo de movimento para rotação visual (em graus) */
    protected double anguloMovimento = 0;

    // === CONSTRUTOR BASE ===

    /**
     * Construtor base para todos os projéteis.
     * 
     * Inicializa parâmetros básicos, carrega a imagem e armazena
     * uma cópia original para rotações futuras sem perda de qualidade.
     * O movimento deve ser configurado pelas subclasses.
     * 
     * @param dono Ator que disparou o projétil
     * @param velocidade Velocidade em pixels por act
     * @param dano Dano causado ao atingir alvo
     */
    public Projetil(Actor dono, int velocidade, int dano) {
        this.dono = dono;
        this.velocidade = velocidade;
        this.dano = dano;
        this.dx = 0;
        this.dy = 0;
        this.anguloMovimento = 0;

        carregarSprites();
    }

    /**
     * Cria uma imagem circular dourada para o projétil.
     * 
     * Gera programaticamente um círculo dourado com brilho,
     * eliminando a necessidade de arquivos de imagem externos.
     * 
     * @param tamanho Diâmetro do círculo em pixels (recomendado: 8-12)
     * @return Imagem do projétil circular dourado
     */
    protected GreenfootImage criarProjetilCircular(int tamanho) {
        GreenfootImage img = new GreenfootImage(tamanho, tamanho);

        // Cores douradas
        Color douradoEscuro = new Color(184, 134, 11);   // Borda
        Color douradoMedio = new Color(218, 165, 32);    // Meio
        Color douradoClaro = new Color(255, 215, 0);     // Centro (brilho)

        int centro = tamanho / 2;
        int raio = tamanho / 2;

        // Desenha círculo com gradiente do centro para fora
        for (int x = 0; x < tamanho; x++) {
            for (int y = 0; y < tamanho; y++) {
                int dx = x - centro;
                int dy = y - centro;
                double distancia = Math.sqrt(dx * dx + dy * dy);

                if (distancia <= raio) {
                    // Calcula cor baseada na distância do centro
                    double proporcao = distancia / raio;

                    if (proporcao < 0.3) {
                        // Centro brilhante
                        img.setColorAt(x, y, douradoClaro);
                    } else if (proporcao < 0.7) {
                        // Meio
                        img.setColorAt(x, y, douradoMedio);
                    } else {
                        // Borda escura
                        img.setColorAt(x, y, douradoEscuro);
                    }
                }
            }
        }

        return img;
    }

    // === MÉTODOS ABSTRATOS ===

    /**
     * Carrega e configura a aparência visual do projétil.
     * 
     * Subclasses devem implementar este método para carregar
     * sua imagem específica e aplicar redimensionamento se necessário.
     * O método é chamado automaticamente durante o construtor.
     */
    protected abstract void carregarSprites();

    // === CICLO DE VIDA DO GREENFOOT ===

    /**
     * Método chamado automaticamente pelo Greenfoot quando o
     * projétil é adicionado ao mundo.
     * 
     * Marca o projétil como inicializado, permitindo o uso seguro
     * de getX() e getY() que antes causavam "Actor not in world".
     * 
     * @param mundo Mundo ao qual o projétil foi adicionado
     */
    @Override
    protected void addedToWorld(World mundo) {
        super.addedToWorld(mundo);
        inicializado = true;
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Controla o ciclo de vida completo do projétil:
     * 1. Move-se na direção configurada
     * 2. Atualiza rotação visual
     * 3. Verifica colisões com obstáculos e alvos
     * 4. Remove-se se sair dos limites do mundo
     * 
     * Executa apenas se o projétil estiver inicializado e no mundo.
     */
    @Override
    public void act() {
        if (!inicializado || getWorld() == null) return;

        mover();
        verificarColisao();
        removerSeForaDosLimites();
    }

    // === SISTEMA DE MOVIMENTO ===

    /**
     * Configura movimento em uma das 4 direções cardinais.
     * 
     * Método seguro que não depende de getX()/getY(), podendo
     * ser chamado durante o construtor. Ideal para inimigos
     * com padrões de tiro fixos.
     * 
     * @param direcao Direção do movimento (0=cima, 1=direita, 2=baixo, 3=esquerda)
     */
    protected void configurarMovimentoDirecao(int direcao) {
        switch (direcao) {
            case 0: dx = 0;  dy = -velocidade; break; // Cima
            case 1: dx = velocidade; dy = 0;   break; // Direita
            case 2: dx = 0;  dy = velocidade;  break; // Baixo
            case 3: dx = -velocidade; dy = 0;  break; // Esquerda
        }
        calcularAnguloMovimento();
    }

    /**
     * Configura movimento em direção exata a um ponto.
     * 
     * Calcula vetor normalizado para garantir velocidade constante
     * em qualquer direção. REQUER que o projétil já esteja no mundo.
     * 
     * @param destinoX Coordenada X do ponto de destino
     * @param destinoY Coordenada Y do ponto de destino
     */
    protected void configurarMovimentoParaPonto(int destinoX, int destinoY) {
        if (!inicializado || getWorld() == null) return;

        double distancia = Math.hypot(destinoX - getX(), destinoY - getY());
        if (distancia > 0) {
            dx = ((destinoX - getX()) / distancia) * velocidade;
            dy = ((destinoY - getY()) / distancia) * velocidade;
            calcularAnguloMovimento();
        }
    }

    /**
     * Configura movimento que passa próximo a um alvo.
     * 
     * Calcula direção que erra propositalmente o alvo por uma
     * distância lateral especificada, criando tiros mais desafiadores.
     * 
     * @param alvoX Coordenada X do alvo original
     * @param alvoY Coordenada Y do alvo original
     * @param distanciaErro Distância lateral do erro em pixels
     */
    protected void configurarMovimentoErrandoAlvo(int alvoX, int alvoY, int distanciaErro) {
        if (!inicializado || getWorld() == null) return;

        boolean errarParaDireita = Greenfoot.getRandomNumber(2) == 0;
        int erroX = errarParaDireita ? distanciaErro : -distanciaErro;

        int pontoX = alvoX + erroX;
        int pontoY = alvoY;

        configurarMovimentoParaPonto(pontoX, pontoY);
    }

    /**
     * Move o projétil baseado nas componentes dx/dy.
     * 
     * Converte coordenadas double para int usando arredondamento
     * para manter precisão decimal ao longo do movimento.
     */
    protected void mover() {
        if (dx != 0 || dy != 0) {
            int novoX = getX() + (int)Math.round(dx);
            int novoY = getY() + (int)Math.round(dy);
            setLocation(novoX, novoY);
        }
    }

    // === SISTEMA DE ROTAÇÃO VISUAL ===

    /**
     * Calcula o ângulo do movimento baseado nas componentes dx/dy.
     * 
     * Converte o vetor de movimento para ângulo em graus usando
     * arcotangente. Em Greenfoot: 0° = cima, 90° = direita, 180° = baixo, 270° = esquerda
     * IMPORTANTE: A imagem original do projétil aponta para a DIREITA (90° no Greenfoot)
     * Calculado automaticamente quando o movimento é configurado.
     */
    protected void calcularAnguloMovimento() {
        if (dx != 0 || dy != 0) {
            // Calcula ângulo matemático onde 0° = direita
            // Em Greenfoot, Y cresce para BAIXO, então invertemos dy
            double anguloMath = Math.toDegrees(Math.atan2(-dy, dx));

            // Como a imagem original aponta para DIREITA (não para cima),
            // não precisamos somar 90°, apenas normalizar
            anguloMovimento = anguloMath;

            // Normaliza para 0-360
            if (anguloMovimento < 0) {
                anguloMovimento += 360;
            }
        }
    }

    /**
     * Configura movimento baseado na rotação atual
     * 
     */
    protected void configurarMovimentoPorRotacao() {
        double anguloRad = Math.toRadians(getRotation());
        dx = Math.cos(anguloRad) * velocidade;
        dy = Math.sin(anguloRad) * velocidade;
        calcularAnguloMovimento();
    }

    // === SISTEMA DE COLISÃO ===

    /**
     * Verifica todas as colisões possíveis do projétil.
     * 
     * Verifica colisão com obstáculos estáticos (paredes/pedras)
     * e, dependendo do dono do projétil, com inimigos ou jogador.
     * Remove o projétil imediatamente após qualquer colisão.
     */
    protected void verificarColisao() {
        if (getWorld() == null) return;

        if (isTouching(Parede.class) || isTouching(Pedra.class)) {
            getWorld().removeObject(this);
            return;
        }

        if (dono instanceof Player) {
            acertarInimigos();
        } else {
            acertarPlayer();
        }
    }

    /**
     * Processa colisão com inimigos (quando disparado pelo jogador).
     * 
     * Verifica colisão com Zumbis (morte instantânea) e Boss
     * (aplica dano). Remove o projétil após acertar qualquer alvo.
     */
    protected void acertarInimigos() {
        if (getWorld() == null) return;

        Zumbi zumbi = (Zumbi) getOneIntersectingObject(Zumbi.class);
        if (zumbi != null) {
            getWorld().removeObject(zumbi);
            getWorld().removeObject(this);
            return;
        }

        Boss boss = (Boss) getOneIntersectingObject(Boss.class);
        if (boss != null) {
            boss.receberDano(dano);
            getWorld().removeObject(this);
        }
    }

    /**
     * Processa colisão com o jogador (quando disparado por inimigos).
     * 
     * Usa detecção de colisão circular baseada na hitbox real do Player
     * para maior precisão e justiça no gameplay.
     * 
     * Aplica dano ao jogador através do sistema PlayerStats e
     * remove o projétil após o impacto.
     */
    protected void acertarPlayer() {
        if (getWorld() == null) return;

        Player player = (Player) getOneIntersectingObject(Player.class);
        if (player != null) {
            // Verifica colisão circular precisa usando a hitbox do player
            int distanciaX = Math.abs(getX() - player.getX());
            int distanciaY = Math.abs(getY() - player.getY());
            double distancia = Math.hypot(distanciaX, distanciaY);

            // Raio da hitbox do player (usando getter existente)
            int raioHitboxPlayer = player.getRaioHitbox();
            // Raio do projétil (50% do tamanho da imagem - ajuste se necessário)
            int raioProjetil = Math.min(getImage().getWidth(), getImage().getHeight()) / 2;

            // Colisão ocorre quando a distância é menor que a soma dos raios
            if (distancia < raioHitboxPlayer + raioProjetil) {
                ControladorPlayer.getInstancia().perderVida();
                getWorld().removeObject(this);
            }
        }
    }

    /**
     * Remove o projétil se sair dos limites visíveis do mundo.
     * 
     * Previne acúmulo de objetos fora da tela e otimiza desempenho.
     * Verifica todas as quatro bordas do mundo.
     */
    protected void removerSeForaDosLimites() {
        if (getWorld() == null) return;

        if (getX() <= 0 || getX() >= getWorld().getWidth() ||
        getY() <= 0 || getY() >= getWorld().getHeight()) {
            getWorld().removeObject(this);
        }
    }

    // === GETTERS PÚBLICOS ===

    /**
     * Retorna o dano causado por este projétil.
     * 
     * @return Quantidade de dano
     */
    public int getDano() {
        return dano;
    }

    /**
     * Retorna a velocidade atual do projétil.
     * 
     * @return Velocidade em pixels por act
     */
    public int getVelocidade() {
        return velocidade;
    }

    /**
     * Retorna o ator que disparou este projétil.
     * 
     * @return Referência ao ator dono
     */
    public Actor getDono() {
        return dono;
    }

    /**
     * Verifica se o projétil está inicializado e pronto.
     * 
     * @return true se já foi adicionado ao mundo, false caso contrário
     */
    public boolean estaInicializado() {
        return inicializado;
    }

    /**
     * Retorna o ângulo atual do movimento.
     * 
     * @return Ângulo em graus (0° = cima, 90° = direita, etc.)
     */
    public double getAnguloMovimento() {
        return anguloMovimento;
    }
}