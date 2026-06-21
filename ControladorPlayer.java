import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe responsável por gerenciar o estado global do jogo.
 * 
 * Implementa um sistema singleton que mantém e controla os principais
 * atributos do jogador como moedas, vidas, chave, antídoto, arma equipada
 * e sistema de vida com corações entre diferentes cenários e mundos do jogo.
 * 
 * Utiliza o padrão Singleton para garantir uma única instância
 * compartilhada em todo o jogo.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 3.0.0 
 * @since 02.12.2025
 */
public class ControladorPlayer {

    /** Instância única da classe (padrão Singleton) */
    private static ControladorPlayer instancia;

    /** Instância para a classe cronometro.*/
    private Cronometro cronometro;

    /** Quantidade atual de moedas coletadas pelo jogador */
    private int moedas;

    /** Quantidade total de moedas coletadas pelo jogador */
    private int moedasColetadas;
    
    /** Número atual de vidas/corações do jogador */
    private int vidas;

    /** Vida máxima do jogador em corações */
    private int vidaMaxima;

    /** Arma atualmente equipada pelo jogador (1, 2, 3...) */
    private int armaAtual;

    /** Indica se o jogador possui alguma arma */
    private boolean temArma;

    /** Indica se o jogador possui a chave para progressão no jogo */
    private boolean temChave;

    /** Indica se o jogador possui o antídoto para se curar */
    private boolean temAntidoto;

    /**
     * Construtor privado para implementar o padrão Singleton.
     * 
     * Inicializa os valores padrão do jogador:
     * - 0 moedas
     * - 3 vidas/corações
     * - 3 vida máxima
     * - Arma 1 (padrão, quando obtiver)
     * - Sem arma inicialmente
     * - Sem chave
     * - Sem antídoto
     */
    private ControladorPlayer() {
        this.moedas = 0;
        this.vidas = 3;
        this.vidaMaxima = 3;
        this.armaAtual = 1;
        this.temArma = false;
        this.temChave = false;
        this.temAntidoto = false;
        this.cronometro = new Cronometro();
    }

    /**
     * Retorna a instância única de PlayerStats.
     * 
     * Se não existir uma instância, cria uma nova. Caso contrário,
     * retorna a instância existente (padrão Singleton).
     * 
     * @return Instância única de PlayerStats
     */
    public static ControladorPlayer getInstancia() {
        if (instancia == null) {
            instancia = new ControladorPlayer();
        }
        return instancia;
    }

    // === CRONOMETRO ===    

    /**
     * Inicia a contagem do tempo da run.
     * Deve ser chamado quando o jogador começa o jogo.
     */
    public void iniciarCronometro() {
        cronometro.iniciar();
    }

    /**
     * Para a contagem do tempo.
     * Deve ser chamado quando o jogador termina ou morre.
     */
    public void pararCronometro() {
        cronometro.parar();
    }

    /**
     * Retorna o cronômetro para acesso direto.
     * 
     * @return Instância do cronômetro
     */
    public Cronometro getCronometro() {
        return cronometro;
    }

    /**
     * Retorna o tempo formatado da run.
     * 
     * @return Tempo no formato MM:SS
     */
    public String getTempoFormatado() {
        return cronometro.getTempoFormatado();
    }

    // === SISTEMA DE MOEDAS ===
    /**
     * Adiciona moedas ao total do jogador.
     * 
     * @param valor Quantidade de moedas a serem adicionadas (valor positivo)
     */
    public void addMoeda(int valor) {
        moedas += valor;
        moedasColetadas += valor;
    }

    /**
     * Remove moedas do jogador (usado em compras na loja).
     * 
     * Garante que as moedas não fiquem negativas.
     * 
     * @param valor Quantidade de moedas a serem removidas
     * @return true se a remoção foi bem-sucedida, false se não tinha moedas suficientes
     */
    public boolean removerMoedas(int valor) {
        if (moedas >= valor) {
            moedas -= valor;
            return true;
        }
        return false;
    }

    /**
     * Retorna a quantidade atual de moedas.
     * 
     * @return Número total de moedas coletadas
     */
    public int getMoedas() {
        return moedas;
    }
    
    /**
     * Retorna a quantidade atual de moedas.
     * 
     * @return Número total de moedas coletadas
     */
    public int getTotalMoedas() {
        return moedasColetadas;
    }

    /**
     * Define um valor específico para as moedas do jogador.
     * 
     * @param valor Novo número de moedas
     */
    public void setMoedas(int valor) {
        moedas = Math.max(0, valor);
    }

    // === SISTEMA DE VIDA ===

    /**
     * Define um valor específico para as vidas do jogador.
     * 
     * @param valor Novo número de vidas (não pode exceder vida máxima)
     */
    public void setVidas(int valor) {
        vidas = Math.min(valor, vidaMaxima);
        vidas = Math.max(0, vidas);
    }

    /**
     * Retorna o número atual de vidas do jogador.
     * 
     * @return Quantidade de vidas/corações restantes
     */
    public int getVidas() {
        return vidas;
    }

    /**
     * Retorna a vida atual do jogador (alias para getVidas).
     * 
     * @return Vida atual em corações
     */
    public int getVidaAtual() {
        return vidas;
    }

    /**
     * Retorna a vida máxima do jogador.
     * 
     * @return Vida máxima em corações
     */
    public int getVidaMaxima() {
        return vidaMaxima;
    }

    /**
     * Reduz uma vida do jogador, se houver vidas disponíveis.
     * 
     * Utilizado quando o jogador sofre dano ou é derrotado por inimigos.
     * Garante que as vidas não ficarão negativas.
     */
    public void perderVida() {
        if (vidas > 0) {
            vidas--;
        }
    }

    /**
     * Recupera vida do jogador (usado com analgésicos/poções).
     * 
     * @param quantidade Quantidade de corações a recuperar
     */
    public void recuperarVida(int quantidade) {
        vidas = vidaMaxima;
    }

    /**
     * Verifica se o jogador está morto (sem vidas).
     * 
     * @return true se o jogador não tem mais vidas, false caso contrário
     */
    public boolean estaMorto() {
        return vidas <= 0;
    }

    // === SISTEMA DE ARMAS ===

    /**
     * Define a arma atualmente equipada pelo jogador.
     * 
     * Automaticamente marca que o jogador possui arma.
     * 
     * @param arma Número da arma (1, 2, 3...)
     */
    public void setArmaAtual(int arma) {
        this.armaAtual = arma;
        this.temArma = true;
    }

    /**
     * Retorna a arma atualmente equipada.
     * 
     * @return Número da arma equipada
     */
    public int getArmaAtual() {
        return armaAtual;
    }

    /**
     * Verifica se o jogador possui alguma arma.
     * 
     * @return true se o jogador tem arma, false caso contrário
     */
    public boolean temArma() {
        return temArma;
    }

    /**
     * Define se o jogador possui arma ou não.
     * 
     * Útil para momentos específicos do jogo onde o jogador
     * perde temporariamente a arma ou a encontra pela primeira vez.
     * 
     * @param valor true se possui arma, false caso contrário
     */
    public void setTemArma(boolean valor) {
        this.temArma = valor;
    }

    // ===== SISTEMA DE ITENS =====

    /**
     * Define o estado de posse da chave pelo jogador.
     * 
     * @param valor true se o jogador coletou a chave, false caso contrário
     */
    public void chaveColetada(boolean valor) {
        temChave = valor;
    }

    /**
     * Verifica se o jogador possui a chave necessária para progressão.
     * 
     * @return true se o jogador tem a chave, false caso contrário
     */
    public boolean getChave() {
        return temChave;
    }

    /**
     * Define o estado de posse do antídoto pelo jogador.
     * 
     * Quando o jogador coleta o antídoto na Fase 2, este método
     * deve ser chamado para marcar a conclusão do objetivo.
     * 
     * @param valor true se o jogador coletou o antídoto, false caso contrário
     */
    public void antidotoColetado(boolean valor) {
        temAntidoto = valor;
    }

    /**
     * Verifica se o jogador possui o antídoto.
     * 
     * Útil para verificar se o jogador completou o objetivo da Fase 2
     * ou para validar condições de vitória.
     * 
     * @return true se o jogador tem o antídoto, false caso contrário
     */
    public boolean getAntidoto() {
        return temAntidoto;
    }

    // === SISTEMA DE RESET ===

    /**
     * Reinicia todos os status do jogo para os valores padrão.
     * 
     * Deve ser chamado ao iniciar uma nova partida ou quando o jogador
     * reinicia o jogo após game over. Reseta:
     * - Moedas para 0
     * - Vidas para 3
     * - Vida máxima para 3
     * - Arma para 1 (padrão)
     * - Remove arma (temArma = false)
     * - Remove a chave
     * - Remove o antídoto
     */
    public void resetar() {
        moedas = 0;
        vidas = 3;
        vidaMaxima = 3;
        armaAtual = 1;
        temArma = false;
        temChave = false;
        temAntidoto = false;
        cronometro.resetar();
    }
}