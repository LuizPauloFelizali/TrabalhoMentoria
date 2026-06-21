import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Controlador centralizado para gerenciamento de áudio no jogo.
 * 
 * Implementa um sistema unificado para reprodução de trilha sonora e
 * efeitos sonoros, resolvendo a limitação do Greenfoot de não pausar
 * músicas automaticamente ao trocar de mundos. Fornece controle de
 * volume global e gerencia o ciclo de vida dos recursos de áudio.
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 12.11.2025
 */
public class ControladorAudio {
    /** Instância única da música em reprodução (padrão Singleton implícito) */
    private static GreenfootSound musica;
    
    /** Volume global da música principal (0-100) */
    private static int volume = 50;
    
    /**
     * Toca uma música em loop, parando qualquer música anterior.
     * 
     * @param arquivo Nome do arquivo de áudio a ser reproduzido
     */
    public static void tocarMusica(String arquivo) {
        pararMusica();
        
        musica = new GreenfootSound(arquivo);
        musica.setVolume(volume);
        musica.playLoop();
    }
    
    /**
     * Reproduz um efeito sonoro uma vez com volume fixo.
     * 
     * @param arquivo Nome do arquivo de efeito sonoro a ser reproduzido
     */
    public static void efeitosSonoros(String arquivo) {
        GreenfootSound efeito = new GreenfootSound(arquivo);
        efeito.setVolume(70);
        efeito.play();
    }
    
    /**
     * Reproduz um efeito sonoro uma vez com volume mutável.
     * 
     * @param arquivo Nome do arquivo de efeito sonoro a ser reproduzido
     * @param volume novo
     */
    public static void efeitosSonoros(String arquivo, int volume) {
        GreenfootSound efeito = new GreenfootSound(arquivo);
        efeito.setVolume(volume);
        efeito.play();
    }
    
    /**
     * Para a reprodução da música atual e libera seus recursos.
     */
    public static void pararMusica() {
        if (musica != null) {
            musica.stop();
            musica = null;
        }
    }
    
    /**
     * Define o volume global da música principal.
     * 
     * @param novoVolume Novo volume entre 0 (mudo) e 100 (máximo)
     */
    public static void setVolume(int novoVolume) {
        if (novoVolume >= 0 && novoVolume <= 100) {
            volume = novoVolume;
            if (musica != null) {
                musica.setVolume(volume);
            }
        }
    }
    
    /**
     * Retorna o volume global atual da música.
     * 
     * @return Volume atual entre 0 e 100
     */
    public static int getVolume() {
        return volume;
    }
}