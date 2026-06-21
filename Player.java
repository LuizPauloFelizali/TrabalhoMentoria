import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList; 
import java.util.List;
/**
 * Classe que representa o personagem principal controlado pelo jogador.
 * 
 * Gerencia toda a lógica do jogador incluindo movimentação, colisões,
 * sistema de vida, interações com objetos e estados especiais como
 * invencibilidade. Implementa sprites direcionais e sistema de hitbox
 * circular para colisões mais precisas e naturais.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class Player extends Actor {
    /** Velocidade de movimento do jogador em pixels por act */
    private static final int VELOCIDADE = 2;

    /** Duração da invencibilidade após tomar dano (em acts) */
    private static final int TEMPO_INVENCIBILIDADE = 60;

    /** Tamanho das sprites do jogador em pixels (largura e altura) */
    private static final int TAMANHO_SPRITE = 60;

    /** Porcentagem do tamanho do sprite usada para o raio da hitbox circular */
    private static final int PORCENTAGEM_HITBOX = 70;

    /** Sistema de mensagens para feedback ao jogador */
    private Mensagem mensagem;

    /** Array contendo as sprites do jogador para cada direção */
    private GreenfootImage[] sprites;

    /** Direção atual do jogador (0=cima, 1=direita, 2=baixo, 3=esquerda) */
    private int direcaoAtual;

    /** Contador de tempo restante de invencibilidade */
    private int tempoInvencivel;

    /** Raio da hitbox circular para detecção de colisões */
    private int raioHitbox;

    /** Cooldown de controle para cadência dos disparos */
    private int cooldownAtual;

    /** Controla se está em "modo interação" (mensagem especial ativa) */
    private boolean emInteracao = false;
    private int tempoInteracao = 0;

    /**
     * Construtor da classe Player.
     * 
     * Inicializa o jogador com valores padrão, carrega as sprites
     * direcionais e configura o sistema de hitbox circular para
     * colisões mais naturais.
     */
    public Player() {
        this.tempoInvencivel = 0;
        this.direcaoAtual = 2;
        this.raioHitbox = (TAMANHO_SPRITE * PORCENTAGEM_HITBOX) / 100;
        carregarSprites();
    }

    /**
     * Chamado quando o jogador é adicionado ao mundo.
     * 
     * @param world Mundo ao qual o jogador foi adicionado
     */
    protected void addedToWorld(World world) {
        this.mensagem = new Mensagem(world);
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * 
     * Controla todo o comportamento do jogador a cada frame,
     * incluindo atualização de estados, movimentação, interações
     * e verificação de colisões.
     */
    public void act() {
        if (estaMorto()) {
            processarMorte();
            return;
        }

        atualizarEstados();
        processarMovimento();
        processarInteracoes();
        processarColisoes();
        processarDisparos();
    }

    /**
     * Carrega e prepara as sprites direcionais do jogador.
     * 
     * Inicializa o array com sprites para as 4 direções principais
     * e redimensiona cada uma para o tamanho padrão definido.
     */
    private void carregarSprites() {
        if(!ControladorPlayer.getInstancia().temArma()) {
            sprites = new GreenfootImage[4];
            sprites[0] = new GreenfootImage("player_cima.png");
            sprites[1] = new GreenfootImage("player_direita.png");
            sprites[2] = new GreenfootImage("player_baixo.png");
            sprites[3] = new GreenfootImage("player_esquerda.png");
        }
        if(ControladorPlayer.getInstancia().temArma()) {
            sprites = new GreenfootImage[4];
            sprites[0] = new GreenfootImage("player_armado_cima.png");
            sprites[1] = new GreenfootImage("player_armado_direita.png");
            sprites[2] = new GreenfootImage("player_armado_baixo.png");
            sprites[3] = new GreenfootImage("player_armado_esquerda.png");
        }
        for (int i = 0; i < 4; i++) {
            sprites[i].scale(TAMANHO_SPRITE, TAMANHO_SPRITE);
        }
        setImage(sprites[direcaoAtual]);
    }

    // === ESTADOS ===

    /**
     * Verifica se o jogador está morto.
     * 
     * @return true se o jogador não possui mais vidas, false caso contrário
     */
    private boolean estaMorto() {
        return ControladorPlayer.getInstancia().getVidas() <= 0;
    }

    /**
     * Verifica se o jogador está em estado de invencibilidade.
     * 
     * A invencibilidade é um período de recuo após tomar dano de fantasmas
     * que impede dano adicional durante um curto período.
     * 
     * @return true se o jogador está invencível, false caso contrário
     */
    private boolean estaInvencivel() {
        return tempoInvencivel > 0;
    }

    /**
     * Atualiza todos os estados temporários do jogador.
     */
    private void atualizarEstados() {
        atualizarInvencibilidade();
        mensagem.atualizar();
    }

    /**
     * Atualiza o contador de invencibilidade.
     */
    private void atualizarInvencibilidade() {
        if (tempoInvencivel > 0) {
            tempoInvencivel--;
        }
    }

    // === MOVIMENTAÇÃO ===

    /**
     * Processa toda a lógica de movimentação do jogador.
     */
    private void processarMovimento() {
        int dx = calcularMovimentoHorizontal();
        int dy = calcularMovimentoVertical();

        if (dx != 0 || dy != 0) {
            atualizarDirecao(dx, dy);
        }

        moverComColisao(dx, dy);
    }

    /**
     * Atualiza a direção e sprite do jogador baseado no movimento.
     * 
     * @param dx Componente horizontal do movimento
     * @param dy Componente vertical do movimento
     */
    private void atualizarDirecao(int dx, int dy) {
        if (dx > 0) direcaoAtual = 1;
        else if (dx < 0) direcaoAtual = 3;
        else if (dy > 0) direcaoAtual = 2;
        else if (dy < 0) direcaoAtual = 0;

        setImage(sprites[direcaoAtual]);
    }

    /**
     * Calcula o movimento horizontal baseado na entrada do teclado.
     * 
     * @return Velocidade horizontal (-VELOCIDADE, 0 ou +VELOCIDADE)
     */
    private int calcularMovimentoHorizontal() {
        if (Greenfoot.isKeyDown("a")) return -VELOCIDADE;
        if (Greenfoot.isKeyDown("d")) return VELOCIDADE;
        return 0;
    }

    /**
     * Calcula o movimento vertical baseado na entrada do teclado.
     * 
     * @return Velocidade vertical (-VELOCIDADE, 0 ou +VELOCIDADE)
     */
    private int calcularMovimentoVertical() {
        if (Greenfoot.isKeyDown("w")) return -VELOCIDADE;
        if (Greenfoot.isKeyDown("s")) return VELOCIDADE;
        return 0;
    }

    /**
     * Move o jogador verificando colisões em ambas as direções.
     * 
     * @param dx Componente horizontal do movimento
     * @param dy Componente vertical do movimento
     */
    private void moverComColisao(int dx, int dy) {
        if (dx != 0) {
            moverHorizontal(dx);
        }
        if (dy != 0) {
            moverVertical(dy);
        }
    }

    /**
     * Move o jogador horizontalmente com verificação de colisão.
     * 
     * @param dx Distância a ser movida horizontalmente
     */
    private void moverHorizontal(int dx) {
        setLocation(getX() + dx, getY());
        if (colidindoComParede()) {
            setLocation(getX() - dx, getY());
        }
    }

    /**
     * Move o jogador verticalmente com verificação de colisão.
     * 
     * @param dy Distância a ser movida verticalmente
     */
    private void moverVertical(int dy) {
        setLocation(getX(), getY() + dy);
        if (colidindoComParede()) {
            setLocation(getX(), getY() - dy);
        }
    }

    /**
     * Verifica se o jogador está colidindo com qualquer tipo de parede.
     * 
     * Utiliza um sistema de hitbox circular para colisões mais naturais,
     * evitando colisões excessivas com paredes e obstáculos.
     * 
     * @return true se está colidindo com alguma parede, false caso contrário
     */
    private boolean colidindoComParede() {
        int margem = (TAMANHO_SPRITE - raioHitbox * 2) / 2;

        return verificarColisaoComParede(margem, Parede.class) || 
        verificarColisaoComParede(margem, Pedra.class);
    }

    /**
     * Verifica colisão com um tipo específico de parede nas quatro direções.
     * 
     * @param margem Margem da hitbox circular
     * @param classeParede Classe da parede a verificar
     * @return true se há colisão em qualquer direção, false caso contrário
     */
    private boolean verificarColisaoComParede(int margem, Class classe) {
        // Se for Pedra, usa colisão circular customizada
        if (classe == Pedra.class) {
            return verificarColisaoCircularComPedra(margem);
        }

        // Para paredes normais, usa o sistema original
        return getOneObjectAtOffset(margem, 0, classe) != null ||
        getOneObjectAtOffset(-margem, 0, classe) != null ||
        getOneObjectAtOffset(0, margem, classe) != null ||
        getOneObjectAtOffset(0, -margem, classe) != null;
    }

    /**
     * Verifica colisão circular específica com pedras.
     * 
     * @param margem Margem da hitbox do jogador
     * @return true se está colidindo com alguma pedra, false caso contrário
     */
    private boolean verificarColisaoCircularComPedra(int margem) {
        Pedra pedra = null;

        pedra = (Pedra) getOneObjectAtOffset(margem, 0, Pedra.class);
        if (pedra != null && pedra.pontoEstaDentro(getX() + margem, getY())) {
            return true;
        }

        pedra = (Pedra) getOneObjectAtOffset(-margem, 0, Pedra.class);
        if (pedra != null && pedra.pontoEstaDentro(getX() - margem, getY())) {
            return true;
        }

        pedra = (Pedra) getOneObjectAtOffset(0, margem, Pedra.class);
        if (pedra != null && pedra.pontoEstaDentro(getX(), getY() + margem)) {
            return true;
        }

        pedra = (Pedra) getOneObjectAtOffset(0, -margem, Pedra.class);
        if (pedra != null && pedra.pontoEstaDentro(getX(), getY() - margem)) {
            return true;
        }

        return false;
    }

    // === INTERAÇÕES ===

    /**
     * Processa todas as interações do jogador com objetos do cenário.
     */
    private void processarInteracoes() {
        verificarInteracaoMoveis();
    }

    /**
     * Processa interações com objetos próximos, tratando a sobreposiçao
     * de mensadens.
     */
    private void verificarInteracaoMoveis() {
        Actor objetoProximo = objetoMuitoProximo();

        if (objetoProximo != null) {
            if (!emInteracao) {
                mensagem.mostrar(getMensagemInteracao(objetoProximo));
            }

            if (Greenfoot.isKeyDown("e")) {
                entrarModoInteracao();
                interagirComMovel(objetoProximo);
            }
        }

        atualizarModoInteracao();
    }

    /**
     * Entra no modo interação (bloqueia mensagens normais).
     */
    private void entrarModoInteracao() {
        emInteracao = true;
        tempoInteracao = 90;
        mensagem.limpar();
    }

    /**
     * Atualiza o modo interação, com o contador rodando no act
     * a 60 frames por segundo.
     */
    private void atualizarModoInteracao() {
        if (tempoInteracao > 0) {
            tempoInteracao--;
            if (tempoInteracao == 0) {
                emInteracao = false;
            }
        }
    }

    /**
     * Verifica se há objeto interagível bem perto.
     * @return O objeto mais próximo encontrado, ou null se nenhum.
     */
    private Actor objetoMuitoProximo() {
        int RAIO = 30;

        java.util.List<Actor> objetos = getNeighbours(RAIO, false, Actor.class);
        Actor maisProximo = null;
        double menorDistancia = Double.MAX_VALUE;

        for (Actor objeto : objetos) {
            if (objeto instanceof Bau ||
            objeto instanceof Moedas ||
            objeto instanceof Carta ||
            objeto instanceof PortaFuga ||
            objeto instanceof PassagemSecreta ||
            objeto instanceof PortaLojaDeArmas ||
            objeto instanceof PassagemSaidaVila ||
            objeto instanceof Antidoto) {

                double distancia = Math.hypot(
                        getX() - objeto.getX(),
                        getY() - objeto.getY()
                    );

                if (distancia < menorDistancia) {
                    menorDistancia = distancia;
                    maisProximo = objeto;
                }
            }
        }

        return maisProximo;
    }

    /**
     * Retorna mensagem específica para cada tipo de objeto.
     */
    private String getMensagemInteracao(Actor objeto) {
        if (objeto instanceof Bau) {
            return "Pressione 'E' para investigar o baú!";
        }
        if (objeto instanceof Moedas) {
            return "Pressione 'E' para coletar moedas!";
        }
        if (objeto instanceof Carta) {
            return "Pressione 'E' para ler a carta!";
        }
        if (objeto instanceof PortaFuga) {
            return "Pressione 'E' para tentar abrir a porta!";
        }
        if (objeto instanceof PassagemSecreta) {
            return "Pressione 'E' para examinar a passagem!";
        }
        if (objeto instanceof Antidoto) {
            return "Pressione 'E' para coletar o antídoto!";
        }
        if (objeto instanceof PortaLojaDeArmas) {
            return "Pressione 'E' para inspecionar essa porta!";
        }
        if (objeto instanceof PassagemSaidaVila) {
            return "Pressione 'E' para sair da vila!";
        }
        return "Pressione 'E' para interagir!";
    }

    /**
     * Interage com o móvel ou objeto que o jogador está tocando.
     */
    private void interagirComMovel(Actor movel) {
        if (movel instanceof ItemInterativo) {
            ((ItemInterativo) movel).investigar(mensagem);
        } 
        else if (movel instanceof Saida) {
            ((Saida) movel).tentarUsar(mensagem);
        }
        else if (movel instanceof Antidoto) {
            interagirComAntidoto((Antidoto) movel);
        }
    }

    /**
     * Processa a interação do jogador com o antídoto.
     * 
     * Busca o HUD da Fase 2 no mundo atual e passa para o antídoto
     * processar a coleta, zerando o cronômetro e ativando o estado
     * de vitória.
     * 
     * @param antidoto Instância do antídoto a ser coletado.
     */
    private void interagirComAntidoto(Antidoto antidoto) {
        // Busca o HUD da Fase 2 no mundo
        World mundo = getWorld();
        List<HUDFaseDois> huds = mundo.getObjects(HUDFaseDois.class);

        if (!huds.isEmpty()) {
            HUDFaseDois hud = huds.get(0);
            antidoto.investigarAntidoto(mensagem, hud);
        } else {
            mensagem.mostrar("Você encontrou o antídoto!");
            ControladorPlayer.getInstancia().antidotoColetado(true);
            mundo.removeObject(antidoto);
        }
    }

    // === SISTEMA DE ARMAS ===

    /**
     * Processa o disparo da arma do jogador.
     * 
     * Ele também processa o som e gera o cooldown da cadência.
     */
    private void processarDisparos() {
        if (!ControladorPlayer.getInstancia().temArma()) return;

        // ⭐ Só quando CLICA (não quando move)
        if (cooldownAtual > 0) {
            cooldownAtual--;
            return;
        }
        if (Greenfoot.mouseClicked(null)) {
            MouseInfo mouse = Greenfoot.getMouseInfo();
            if (mouse == null) return;

            int angulo = (int) Math.toDegrees(
                    Math.atan2(mouse.getY() - getY(), mouse.getX() - getX())
                );

            int arma = ControladorPlayer.getInstancia().getArmaAtual();

            if (arma == 1) {
                ProjetilArmaBoa tiro = new ProjetilArmaBoa(this, 12, 2);
                ControladorAudio.efeitosSonoros("player_tiro.wav", 60);
                tiro.setRotation(angulo);
                getWorld().addObject(tiro, getX(), getY());
                cooldownAtual = tiro.getCooldown();
            } 
            else if (arma == 2) {
                ProjetilArmaRuim tiro = new ProjetilArmaRuim(this, 6, 1);
                ControladorAudio.efeitosSonoros("player_tiro.wav", 60);
                tiro.setRotation(angulo);
                getWorld().addObject(tiro, getX(), getY());
                cooldownAtual = tiro.getCooldown();
            }
        }
    }

    /**
     * Calcula ângulo entre player e mouse
     */
    private int calcularAnguloParaMouse(MouseInfo cursor) {
        int dx = cursor.getX() - getX();
        int dy = cursor.getY() - getY();
        return (int) Math.toDegrees(Math.atan2(dy, dx));
    }

    // === COLISÕES ===

    /**
     * Processa todas as colisões com inimigos.
     */
    private void processarColisoes() {
        verificarColisaoFantasma();
        verificarColisaoSequestrador();
    }

    /**
     * Verifica colisão com fantasmas usando hitbox circular.
     */
    private void verificarColisaoFantasma() {
        Fantasma fantasma = getFantasmaNoRaioCircular();
        if (fantasma != null && !estaInvencivel()) {
            receberDano(1);
            ativarInvencibilidade();
        }
    }

    /**
     * Verifica colisão com sequestrador usando hitbox circular.
     */
    private void verificarColisaoSequestrador() {
        Sequestrador sequestrador = getSequestadorNoRaioCircular();
        if (sequestrador != null) {
            morrerInstantaneamente();
        }
    }

    /**
     * Encontra fantasma dentro do raio da hitbox circular.
     * 
     * @return Fantasma colidindo ou null se não há colisão
     */
    private Fantasma getFantasmaNoRaioCircular() {
        List<Fantasma> fantasmas = getObjectsInRange(raioHitbox, Fantasma.class);
        for (Fantasma fantasma : fantasmas) {
            if (distanciaAte(fantasma) <= raioHitbox) {
                return fantasma;
            }
        }
        return null;
    }

    /**
     * Encontra sequestrador dentro do raio da hitbox circular.
     * 
     * @return Sequestrador colidindo ou null se não há colisão
     */
    private Sequestrador getSequestadorNoRaioCircular() {
        List<Sequestrador> sequestador = getObjectsInRange(raioHitbox, Sequestrador.class);
        for (Sequestrador seq : sequestador) {
            if (distanciaAte(seq) <= raioHitbox) {
                return seq;
            }
        }
        return null;
    }

    /**
     * Calcula a distância euclidiana até outro ator.
     * 
     * @param outro Ator para calcular a distância
     * @return Distância em pixels entre os dois atores
     */
    private double distanciaAte(Actor outro) {
        int dx = getX() - outro.getX();
        int dy = getY() - outro.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    // === VIDA ===

    /**
     * Aplica dano ao jogador.
     * 
     * @param dano Quantidade de dano a ser aplicada
     */
    private void receberDano(int dano) {
        ControladorPlayer.getInstancia().perderVida();
        ControladorAudio.efeitosSonoros("sofrer_dano.wav");
    }

    /**
     * Mata o jogador instantaneamente.
     */
    private void morrerInstantaneamente() {
        ControladorPlayer.getInstancia().setVidas(0);
        processarMorte();
    }

    /**
     * Ativa o estado de invencibilidade do jogador.
     */
    private void ativarInvencibilidade() {
        tempoInvencivel = TEMPO_INVENCIBILIDADE;
    }

    /**
     * Processa a morte do jogador transicionando para tela de game over.
     */
    private void processarMorte() {
        World mundoAtual = getWorld();
        Greenfoot.setWorld(new TelaGameover(mundoAtual));
    }

    // === GETTERS ===

    /**
     * Retorna o raio da hitbox circular do jogador.
     * 
     * @return Raio da hitbox em pixels
     */
    public int getRaioHitbox() {
        return raioHitbox;
    }

    /**
     * Retorna a instância de Mensagem do jogador.
     * 
     * @return Instância de Mensagem para exibir textos na tela
     */
    public Mensagem getMensagem() {
        return mensagem;
    }

}