import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Classe que representa o inimigo sequestrador no jogo.
 * 
 * Implementa um sistema completo de inteligência artificial com dois estados:
 * patrulha automática por pontos pré-definidos e perseguição ativa ao jogador
 * quando detectado. Possui visão limitada por raio e obstruída por paredes,
 * além de diferentes velocidades para cada estado. O Sequestrador causa morte
 * instantânea ao colidir com o jogador e controla dinamicamente a trilha
 * sonora durante a perseguição.
 * 
 * Sistema de Patrulha:
 * - Navega sequencialmente por objetos PontoPatrulha no mundo
 * - Faz pausas breves em cada ponto antes de prosseguir
 * - Retorna automaticamente à rota após perder o jogador
 * 
 * Sistema de Perseguição:
 * - Detecta jogador dentro de raio de visão (200 pixels)
 * - Verifica linha de visão livre (sem paredes bloqueando)
 * - Aumenta velocidade durante perseguição
 * - Altera música para trilha de perseguição
 * - Perde alvo se distância exceder 300 pixels ou se perder visão
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0
 * @since 30.11.2025
 */
public class Sequestrador extends Inimigo {

    // ==================== CONSTANTES DE COMPORTAMENTO ====================

    /** Velocidade de movimento durante o estado de patrulha (pixels por act) */
    private static final double VELOCIDADE_PATRULHA = 1.5;

    /** Velocidade de movimento durante o estado de perseguição (pixels por act) */
    private static final double VELOCIDADE_PERSEGUICAO = 1.7;

    /** Raio máximo de detecção visual do jogador (pixels) */
    private static final int RAIO_VISAO = 200;

    /** 
     * Raio no qual o sequestrador perde o alvo e retorna à patrulha (pixels).
     * Maior que RAIO_VISAO para evitar oscilação entre estados.
     */
    private static final int RAIO_PERDA_ALVO = 300;

    /** Distância mínima considerada como "chegada" em um ponto de patrulha (pixels) */
    private static final int TOLERANCIA_CHEGADA = 15;

    /** Tempo de pausa em cada ponto de patrulha antes de prosseguir (acts) */
    private static final int TEMPO_PAUSA_PONTO = 40;

    // ==================== ESTADO DE PERSEGUIÇÃO ====================

    /** Flag que indica se o sequestrador está atualmente perseguindo o jogador */
    private boolean perseguindo = false;

    // ==================== SISTEMA DE PATRULHA ====================

    /** Lista de pontos que compõem a rota de patrulha do sequestrador */
    private List<PontoPatrulha> rotaPatrulha;

    /** Índice do ponto atual na rota de patrulha (0 até rotaPatrulha.size()-1) */
    private int indiceAtual = 0;

    /** Referência ao ponto de patrulha atual sendo navegado */
    private PontoPatrulha pontoAtual;

    /** Contador de tempo restante de pausa no ponto atual */
    private int tempoPausa = 0;

    /** Flag que indica se a rota de patrulha já foi inicializada */
    private boolean rotaInicializada = false;

    /**
     * Construtor da classe Sequestrador.
     * 
     * Inicializa o sequestrador com velocidade de patrulha, carrega
     * suas sprites direcionais e configura a aparência visual inicial.
     * A rota de patrulha é inicializada automaticamente no primeiro act().
     */
    public Sequestrador() {
        super(VELOCIDADE_PATRULHA);
        carregarSprites();
        atualizarSprite();
    }

    /**
     * Define o comportamento do sequestrador: patrulha ou perseguição.
     * 
     * Executa a lógica de IA do sequestrador:
     * 1. Detecta a presença do jogador (distância e linha de visão)
     * 2. Se perseguindo: Move em direção ao jogador com velocidade aumentada
     * 3. Se patrulhando: Navega pela rota de pontos pré-definidos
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
            patrulharRota();
        }
    }

    /**
     * Carrega e prepara as 4 sprites direcionais do sequestrador.
     * 
     * Carrega sprites para as 4 direções cardinais:
     * - Índice 0: Direita
     * - Índice 1: Cima
     * - Índice 2: Esquerda
     * - Índice 3: Baixo
     * 
     * Todas as sprites são redimensionadas para 90x90 pixels, um pouco
     * maiores que outros inimigos para enfatizar sua importância/perigo.
     */
    @Override
    protected void carregarSprites() {
        sprites = new GreenfootImage[4];

        sprites[0] = new GreenfootImage("sequestrador_direita.png");
        sprites[1] = new GreenfootImage("sequestrador_cima.png");
        sprites[2] = new GreenfootImage("sequestrador_esquerda.png");
        sprites[3] = new GreenfootImage("sequestrador_baixo.png");

        redimensionarSprites(90, 90);
    }

    /**
     * Determina qual sprite usar baseado na direção do movimento.
     * 
     * Prioriza movimento horizontal sobre vertical quando ambos estão
     * presentes, criando animação mais natural em movimentos diagonais.
     * Mantém a última direção quando paradop.
     * 
     * Lógica:
     * - Se |dx| > |dy|: Usa sprite horizontal (direita ou esquerda)
     * - Se |dy| > |dx|: Usa sprite vertical (cima ou baixo)
     * - Se parado (dx=0, dy=0): Mantém sprite anterior
     * 
     * @return Índice da sprite (0-3) correspondente à direção
     */
    @Override
    protected int determinarIndiceSprite() {
        if (dx == 0 && dy == 0) return direcaoAtual;

        boolean movimentoHorizontalPredominante = Math.abs(dx) > Math.abs(dy);

        if (movimentoHorizontalPredominante) {
            if (dx > 0) {
                return 0;  // direita
            } else {
                return 2;  // esquerda
            }
        } else {
            if (dy > 0) {
                return 3;  // baixo
            } else {
                return 1;  // cima
            }
        }
    }

    // ==================== SISTEMA DE DETECÇÃO ====================

    /**
     * Detecta a presença do jogador e gerencia transições de estado.
     * 
     * Verifica continuamente:
     * 1. Se o jogador está visível (sem paredes bloqueando)
     * 2. Distância até o jogador
     * 3. Se deve iniciar ou finalizar perseguição baseado nos raios definidos
     * 
     * Transições de estado:
     * - Inicia perseguição: Jogador visível E distância < RAIO_VISAO
     * - Finaliza perseguição: Jogador invisível OU distância > RAIO_PERDA_ALVO
     * 
     * O raio de perda (300px) é maior que raio de visão (200px), 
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

    // ==================== SISTEMA DE PERSEGUIÇÃO ====================

    /**
     * Inicia o estado de perseguição do sequestrador.
     * 
     * Ativa a flag de perseguição e altera a trilha sonora para a música
     * de perseguição, aumentando a tensão do jogador. A velocidade será
     * automaticamente aumentada para VELOCIDADE_PERSEGUICAO no próximo
     * cálculo de movimento.
     */
    private void iniciarPerseguicao() {
        perseguindo = true;
        ControladorAudio.tocarMusica("perseguicao.wav");
    }

    /**
     * Finaliza o estado de perseguição do sequestrador.
     * 
     * Desativa a flag de perseguição, restaura a trilha sonora normal
     * e retorna para a rota de patrulha no ponto mais próximo. Isso
     * garante retorno suave à patrulha sem teleporte abrupto.
     */
    private void finalizarPerseguicao() {
        perseguindo = false;
        ControladorAudio.tocarMusica("musica_fundo.wav");
        retornarParaRotaMaisProxima();
    }

    /**
     * Executa a perseguição ativa ao jogador.
     * 
     * Move o sequestrador em linha reta em direção ao jogador usando
     * velocidade aumentada (VELOCIDADE_PERSEGUICAO). Se perder a linha
     * de visão (parede bloqueou), finaliza a perseguição imediatamente
     * e para o movimento.
     */
    private void perseguirPlayer() {
        if (haParedeEntre(alvo)) {
            finalizarPerseguicao();
            pararMovimento();
            return;
        }

        calcularMovimentoPara(alvo, VELOCIDADE_PERSEGUICAO);
    }

    /**
     * Verifica se o sequestrador está atualmente em estado de perseguição.
     * 
     * Útil para outras classes (como Casa ou HUD) verificarem o estado
     * do sequestrador para ajustes na interface ou música.
     * 
     * @return true se está perseguindo o jogador, false se está patrulhando
     */
    public boolean estaPerseguindo() {
        return perseguindo;
    }

    // ==================== SISTEMA DE PATRULHA ====================

    /**
     * Executa o comportamento de patrulha entre pontos definidos no mundo.
     * 
     * Sistema de patrulha em 3 etapas:
     * 1. Inicialização (primeira execução): Coleta todos os PontoPatrulha do mundo
     * 2. Pausa: Se em pausa, decrementa contador e permanece parado
     * 3. Navegação: Move em direção ao ponto atual até chegar (tolerância de 15px)
     * 
     * Ao chegar em um ponto:
     * - Avança para próximo índice (circular: volta ao 0 após o último)
     * - Inicia pausa de TEMPO_PAUSA_PONTO acts (40 = ~0.67 segundos)
     * 
     * A rota é percorrida infinitamente em loop circular.
     */
    private void patrulharRota() {
        // Inicializa a rota apenas uma vez no primeiro act
        if (!rotaInicializada) {
            rotaPatrulha = getWorld().getObjects(PontoPatrulha.class);
            rotaInicializada = true;
        }

        // Se está em pausa no ponto, espera sem se mover
        if (tempoPausa > 0) {
            tempoPausa--;
            pararMovimento();
            return;
        }

        // Define o ponto atual se necessário (primeira vez ou após perseguição)
        if (pontoAtual == null) {
            pontoAtual = rotaPatrulha.get(indiceAtual);
        }

        // Navega em direção ao ponto atual
        calcularMovimentoPara(pontoAtual, VELOCIDADE_PATRULHA);

        // Verifica se chegou suficientemente perto do ponto
        if (calcularDistancia(pontoAtual) < TOLERANCIA_CHEGADA) {
            avancarParaProximoPonto();
        }
    }

    /**
     * Avança para o próximo ponto na rota de patrulha circular.
     * 
     * Incrementa o índice com wrap-around usando módulo para criar loop
     * infinito (após último ponto, volta ao primeiro). Atualiza a referência
     * do ponto atual, inicia tempo de pausa e para o movimento para simular
     * uma "verificação" no ponto.
     */
    private void avancarParaProximoPonto() {
        indiceAtual = (indiceAtual + 1) % rotaPatrulha.size();
        pontoAtual = rotaPatrulha.get(indiceAtual);
        tempoPausa = TEMPO_PAUSA_PONTO;
        pararMovimento();
    }

    /**
     * Retorna para a rota de patrulha no ponto mais próximo da posição atual.
     * 
     * Chamado quando a perseguição é finalizada para reintegrar o sequestrador
     * à rota de patrulha de forma natural. Encontra o ponto mais próximo
     * e define como ponto atual, evitando movimento abrupto ou teleporte.
     * 
     * Se a rota não estiver inicializada, não faz nada (proteção contra null).
     */
    private void retornarParaRotaMaisProxima() {
        if (rotaPatrulha == null || rotaPatrulha.isEmpty()) return;

        PontoPatrulha maisProximo = rotaPatrulha.get(0);
        int menorDistancia = calcularDistancia(maisProximo);

        for (PontoPatrulha ponto : rotaPatrulha) {
            int distancia = calcularDistancia(ponto);
            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                maisProximo = ponto;
            }
        }

        indiceAtual = rotaPatrulha.indexOf(maisProximo);
        pontoAtual = maisProximo;
    }
}