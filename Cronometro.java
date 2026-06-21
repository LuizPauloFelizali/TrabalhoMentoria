import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe responsável por medir o tempo de uma run do jogo.
 * Apenas conta o tempo desde o início até o fim.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 01.12.2025
 */
public class Cronometro {
    
    private long tempoInicio;
    private long tempoFim;
    private boolean rodando;
    
    /**
     * Construtor do cronômetro.
     * Inicializa o cronômetro parado.
     */
    public Cronometro() {
        rodando = false;
        tempoInicio = 0;
        tempoFim = 0;
    }
    
    /**
     * Inicia a contagem do tempo.
     * Se já estiver rodando, reinicia a contagem.
     */
    public void iniciar() {
        tempoInicio = System.currentTimeMillis();
        rodando = true;
    }
    
    /**
     * Para a contagem do tempo.
     * Armazena o tempo final.
     */
    public void parar() {
        if (rodando) {
            tempoFim = System.currentTimeMillis();
            rodando = false;
        }
    }
    
    /**
     * Retorna o tempo total em milissegundos.
     * Se estiver rodando, calcula o tempo atual.
     * Se parado, retorna o tempo final.
     * 
     * @return Tempo total em milissegundos
     */
    public long getTempoMilissegundos() {
        if (rodando) {
            return System.currentTimeMillis() - tempoInicio;
        } else {
            return tempoFim - tempoInicio;
        }
    }
    
    /**
     * Retorna o tempo total em segundos.
     * 
     * @return Tempo total em segundos
     */
    public int getTempoSegundos() {
        return (int)(getTempoMilissegundos() / 1000);
    }
    
    /**
     * Formata o tempo em uma string legível.
     * Formato: MM:SS (minutos:segundos)
     * 
     * @return String formatada com o tempo
     */
    public String getTempoFormatado() {
        long tempoMs = getTempoMilissegundos();
        int segundosTotal = (int)(tempoMs / 1000);
        int minutos = segundosTotal / 60;
        int segundos = segundosTotal % 60;
        
        return String.format("%02d:%02d", minutos, segundos);
    }
    
    /**
     * Verifica se o cronômetro está rodando.
     * 
     * @return true se estiver contando, false se parado
     */
    public boolean estaRodando() {
        return rodando;
    }
    
    /**
     * Reinicia o cronômetro para zero.
     * Para o cronômetro se estiver rodando.
     */
    public void resetar() {
        rodando = false;
        tempoInicio = 0;
        tempoFim = 0;
    }
}