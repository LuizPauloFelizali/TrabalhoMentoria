import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * HUD específico para a Fase 1.
 * 
 * Exibe vidas, moedas e se o jogador possui a chave, cinza para 'não' e verde para 'sim'.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public class HUDFaseUm extends HUD {
    
    /**
     * Atualiza a interface do HUD da Fase 1.
     * Exibe vidas (esquerda), moedas (centro) e chave (direita).
     */
    @Override
    protected void atualizar() {
        // CRIA UMA NOVA IMAGEM A CADA FRAME (evita sobreposição)
        img = new GreenfootImage(LARGURA_HUD, ALTURA_HUD);
        
        // Fundo totalmente transparente
        img.setColor(COR_FUNDO);
        img.fill();
        
        // Desenha elementos nas posições da fase 1
        desenharVidas(10);      // Esquerda
        desenharMoedas(90);     // Centro
        desenharChave(170);     // Direita
        
        setImage(img);
    }
}