import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Classe abstrata base para todos os inimigos do jogo.
 * 
 * Fornece funcionalidades comuns a todos os inimigos incluindo:
 * - Sistema de sprites direcionais com atualização automática
 * - Movimentação suave com componentes dx e dy
 * - Detecção e rastreamento do jogador no mundo
 * - Cálculo de distâncias e verificação de linha de visão
 * - Detecção de colisões com paredes e limites do mundo
 * 
 * Subclasses devem implementar:
 * - comportamento(): Lógica específica de movimento/ação do inimigo
 * - carregarSprites(): Carregamento das sprites direcionais específicas
 * - determinarIndiceSprite(): Lógica de seleção de sprite baseada no movimento
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public abstract class Inimigo extends Actor {
    
    // === CONSTANTES ===
    
    /** Tamanho padrão das sprites de inimigos (largura e altura em pixels) */
    protected static final int TAMANHO_SPRITE = 80;
    
    // === MOVIMENTO ====
    
    /** 
     * Componente horizontal da velocidade atual (permite movimento suave com precisão decimal).
     * Valores positivos movem para direita, negativos para esquerda.
     */
    protected double dx = 0;
    
    /** 
     * Componente vertical da velocidade atual (permite movimento suave com precisão decimal).
     * Valores positivos movem para baixo, negativos para cima.
     */
    protected double dy = 0;
    
    /** Velocidade base de movimento do inimigo em pixels por act */
    protected double velocidade;
    
    // === SPRITES ===
    
    /** 
     * Array contendo todas as sprites direcionais do inimigo.
     * O tamanho e organização do array variam por subclasse.
     */
    protected GreenfootImage[] sprites;
    
    /** 
     * Índice da direção atual do inimigo no array de sprites.
     * Usado para manter a última sprite quando o inimigo para de se mover.
     */
    protected int direcaoAtual = 0;
    
    /** 
     * Referência ao jogador no mundo.
     * Inicializada automaticamente pelo método localizarAlvo().
     */
    protected Player alvo;
    
    /**
     * Construtor base para todos os inimigos.
     * 
     * Inicializa a velocidade base do inimigo. Subclasses devem
     * chamar super(velocidade) em seus construtores e então
     * carregar suas sprites específicas.
     * 
     * @param velocidade Velocidade de movimento do inimigo em pixels por act
     */
    public Inimigo(double velocidade) {
        this.velocidade = velocidade;
    }
    
    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Controla o ciclo de atualização padrão de todos os inimigos:
     * 1. Localiza o jogador (se ainda não localizado)
     * 2. Executa o comportamento específico da subclasse
     * 3. Move o inimigo baseado nas velocidades calculadas
     * 4. Atualiza a sprite visual conforme a direção
     * 
     * Subclasses podem sobrescrever este método se precisarem de
     * um ciclo de atualização diferente.
     */
    @Override
    public void act() {
        localizarAlvo();
        comportamento();
        mover();
        atualizarSprite();
    }
    
    // === MÉTODOS ABSTRATOS ===    
    /**
     * Define o comportamento específico de movimento e ação de cada inimigo.
     * 
     * Este método é chamado a cada act() e deve implementar a lógica
     * de tomada de decisão do inimigo (patrulhar, perseguir, atacar, etc).
     * É aqui que dx e dy devem ser calculados.
     * 
     * Exemplos de uso:
     * - Fantasma: Movimento aleatório, muda direção ao colidir com paredes
     * - Sequestrador: Patrulha por pontos ou persegue quando detecta jogador
     * - Zumbi: Persegue jogador constantemente com velocidade lenta
     */
    protected abstract void comportamento();
    
    /**
     * Carrega e prepara as sprites específicas de cada tipo de inimigo.
     * 
     * Este método deve:
     * 1. Inicializar o vwetor sprites[] com o tamanho apropriado
     * 2. Carregar cada imagem de cada mob
     * 3. Redimensionar as sprites usando redimensionarSprites() se necessário
     * 
     * É chamado no construtor da subclasse antes de qualquer movimento.
     */
    protected abstract void carregarSprites();
    
    /**
     * Determina qual índice de sprite usar baseado no movimento atual.
     * 
     * Analisa os valores de dx e dy para decidir qual sprite do array
     * melhor representa a direção do movimento. A lógica varia conforme
     * o número de sprites disponíveis.
     * 
     * @return Índice válido do array sprites[] correspondente à direção atual
     */
    protected abstract int determinarIndiceSprite();
    
    // === MOVIMENTO ===
    
    /**
     * Move o inimigo baseado nas componentes de velocidade dx e dy.
     * 
     * Converte as coordenadas double para int para posicionamento no mundo,
     * usando arredondamento para manter precisão ao longo do tempo. Apenas
     * move se houver velocidade (evita chamadas desnecessárias a setLocation).
     */
    protected void mover() {
        if (dx != 0 || dy != 0) {
            int novoX = getX() + (int)Math.round(dx);
            int novoY = getY() + (int)Math.round(dy);
            setLocation(novoX, novoY);
        }
    }
    
    /**
     * Para completamente o movimento do inimigo.
     * 
     * Zera ambas as componentes de velocidade, fazendo o inimigo
     * permanecer parado até que dx/dy sejam definidos novamente.
     * Útil para pausas, esperas em pontos de patrulha, etc.
     */
    protected void pararMovimento() {
        dx = 0;
        dy = 0;
    }
    
    /**
     * Calcula o movimento em direção a um ator destino específico.
     * 
     * Usa trigonometria para calcular o ângulo até o destino e então
     * decompõe a velocidade desejada em componentes dx e dy. O inimigo
     * se moverá em linha reta em direção ao destino na próxima chamada
     * de mover().
     * 
     * @param destino Ator alvo para onde o inimigo deve se mover
     * @param velocidadeMovimento Velocidade a ser aplicada (pixels por act)
     */
    protected void calcularMovimentoPara(Actor destino, double velocidadeMovimento) {
        double angulo = Math.atan2(destino.getY() - getY(), destino.getX() - getX());
        dx = Math.cos(angulo) * velocidadeMovimento;
        dy = Math.sin(angulo) * velocidadeMovimento;
    }
    
    /**
     * Calcula o movimento em uma direção angular específica.
     * 
     * Converte um ângulo em graus para componentes dx e dy usando
     * a velocidade especificada. Útil para movimento em direções
     * pré-definidas (0°=direita, 90°=baixo, 180°=esquerda, 270°=cima).
     * 
     * @param anguloGraus Ângulo de movimento em graus (0-360)
     * @param velocidadeMovimento Velocidade a ser aplicada (pixels por act)
     */
    protected void calcularMovimentoPorAngulo(int anguloGraus, double velocidadeMovimento) {
        double anguloRadianos = Math.toRadians(anguloGraus);
        dx = Math.cos(anguloRadianos) * velocidadeMovimento;
        dy = Math.sin(anguloRadianos) * velocidadeMovimento;
    }
    
    // === SPRITES ===
    
    /**
     * Atualiza a sprite visual do inimigo baseado na direção do movimento.
     * 
     * Chama determinarIndiceSprite() para descobrir qual sprite usar e então
     * atualiza a imagem do ator. Inclui validação de índices para prevenir
     * erros. Mantém a última direção válida se o
     * índice retornado for inválido.
     */
    protected void atualizarSprite() {
        int indice = determinarIndiceSprite();
        
        if (sprites != null && indice >= 0 && indice < sprites.length) {
            if (sprites[indice] != null) {
                setImage(sprites[indice]);
                direcaoAtual = indice;
            }
        }
    }
    
    /**
     * Redimensiona todas as sprites carregadas para dimensões específicas.
     * 
     * Percorre o array de sprites e aplica scale() em cada uma,
     * pulando elementos null. Deve ser chamado após carregar todas
     * as imagens no método carregarSprites().
     * 
     * @param largura Largura desejada em pixels
     * @param altura Altura desejada em pixels
     */
    protected void redimensionarSprites(int largura, int altura) {
        if (sprites == null) return;
        
        for (int i = 0; i < sprites.length; i++) {
            if (sprites[i] != null) {
                sprites[i].scale(largura, altura);
            }
        }
    }
    
    // === DETECÇÃO ===
    
    /**
     * Localiza e armazena referência ao jogador no mundo.
     * 
     * Procura pelo jogador apenas se ainda não foi localizado (alvo == null),
     * assumindo que existe apenas um jogador no cenário. Uma vez localizado,
     * a referência é mantida para acesso rápido em futuras verificações.
     */
    protected void localizarAlvo() {
        if (alvo == null) {
            List<Player> jogadores = getWorld().getObjects(Player.class);
            if (!jogadores.isEmpty()) {
                alvo = jogadores.get(0);
            }
        }
    }
    
    /**
     * Calcula a distância euclidiana até outro ator no mundo.
     * 
     * Usa o teorema de Pitágoras (hipotenusa) para calcular a distância
     * em linha reta entre este inimigo e o ator destino, ignorando paredes
     * e obstáculos.
     * 
     * @param destino Ator alvo para cálculo da distância
     * @return Distância em pixels entre os dois atores
     */
    protected int calcularDistancia(Actor destino) {
        return (int) Math.hypot(getX() - destino.getX(), getY() - destino.getY());
    }
    
    /**
     * Verifica se há paredes bloqueando a linha de visão até um destino.
     * 
     * Traça uma linha imaginária entre este inimigop
     * e o destino, verificando a cada 5 pixels se há uma parede.
     * Útil para sistemas de detecção de jogador que requerem linha de visão
     * desobstruída.
     * 
     * @param destino Ator alvo para verificação de linha de visão
     * @return true se há pelo menos uma parede bloqueando, false se a visão está livre
     */
    protected boolean haParedeEntre(Actor destino) {
        int passos = calcularDistancia(destino) / 5;
        int angulo = (int) Math.toDegrees(
            Math.atan2(destino.getY() - getY(), destino.getX() - getX())
        );
        
        for (int i = 1; i <= passos; i++) {
            int x = getX() + (int)(i * 5 * Math.cos(Math.toRadians(angulo)));
            int y = getY() + (int)(i * 5 * Math.sin(Math.toRadians(angulo)));
            
            if (!dentroDoMundo(x, y)) continue;
            
            if (temParedeNaPosicao(x, y)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Verifica se uma coordenada está dentro dos limites válidos do mundo.
     * 
     * Previne erros ao verificar posições que estariam fora do mundo,
     * retornando false para qualquer coordenada negativa ou além das
     * dimensões do mundo.
     * 
     * @param x Coordenada X a verificar
     * @param y Coordenada Y a verificar
     * @return true se a posição está dentro do mundo, false caso contrário
     */
    protected boolean dentroDoMundo(int x, int y) {
        return x >= 0 && x < getWorld().getWidth() && 
               y >= 0 && y < getWorld().getHeight();
    }
    
    /**
     * Verifica se existe uma parede em uma posição específica do mundo.
     * 
     * Obtém todos os atores na posição e verifica se algum é instância
     * da classe Parede. Usado pelo raycasting de linha de visão.
     * 
     * @param x Coordenada X da posição a verificar
     * @param y Coordenada Y da posição a verificar
     * @return true se há pelo menos uma parede na posição, false caso contrário
     */
    protected boolean temParedeNaPosicao(int x, int y) {
        List<Actor> objetosNoLocal = getWorld().getObjectsAt(x, y, Actor.class);
        for (Actor obj : objetosNoLocal) {
            if (obj instanceof Parede) {
                return true;
            }
        }
        return false;
    }
    
    // === COLISÕES ===
    
    /**
     * Verifica se o inimigo está em algum dos limites externos do mundo.
     * 
     * Útil para inimigos que precisam mudar de direção ou comportamento
     * ao atingir as bordas do mapa (como o Fantasma que muda direção
     * aleatoriamente ao colidir).
     * 
     * @return true se está em qualquer borda (esquerda, direita, cima ou baixo), false caso contrário
     */
    protected boolean estaNoLimiteDoMundo() {
        return getX() <= 0 || getX() >= getWorld().getWidth() - 1 ||
               getY() <= 0 || getY() >= getWorld().getHeight() - 1;
    }
    
    /**
     * Verifica colisão com o jogador usando o sistema de hitbox circular.
     * 
     * Compara a distância até o jogador com o raio da hitbox circular
     * do jogador. Este método respeita o sistema de colisão mais preciso
     * implementado na classe Player.
     * 
     * @return true se está colidindo com o jogador, false caso contrário
     */
    protected boolean estaColidindoComPlayer() {
        if (alvo == null) {
            return false;
        }
        
        int distancia = calcularDistancia(alvo);
        int raioColisao = alvo.getRaioHitbox();
        
        return distancia <= raioColisao;
    }
    
    // === GETTERS E SETTERS ===
    
    /**
     * Retorna a velocidade base atual do inimigo.
     * 
     * @return Velocidade em pixels por act
     */
    public double getVelocidade() {
        return velocidade;
    }
    
    /**
     * Define uma nova velocidade base para o inimigo.
     * 
     * Útil para power-ups temporários, estados especiais, ou ajustes
     * dinâmicos de dificuldade durante o jogo.
     * 
     * @param velocidade Nova velocidade em pixels por act
     */
    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }
}