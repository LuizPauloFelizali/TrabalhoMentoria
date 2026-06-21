import greenfoot.*;

/**
 * HUD especializado para a tela de vitória.
 * Exibe as estatísticas finais da run de forma visual e atrativa.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 03.12.2025
 */
public class Estatisticas extends Actor {
    /** Largura do painel de estatísticas */
    private static final int LARGURA = 320;
    
    /** Altura do painel de estatísticas */
    private static final int ALTURA = 200;
    
    /** Imagem do HUD de vitória */
    private GreenfootImage img;
    
    /** Controlador do jogador para acessar estatísticas */
    private ControladorPlayer stats;
    
    /**
     * Construtor do HUD de vitória.
     * Inicializa e desenha todas as estatísticas.
     */
    public Estatisticas() {
        stats = ControladorPlayer.getInstancia();
        stats.pararCronometro(); // Garante que o cronômetro está parado
        
        img = new GreenfootImage(LARGURA, ALTURA);
        desenharEstatisticas();
        setImage(img);
    }
    
    /**
     * Desenha o painel completo de estatísticas da vitória.
     */
    private void desenharEstatisticas() {
        // Fundo semi-transparente
        img.setColor(new Color(0, 0, 0, 180));
        img.fillRect(0, 0, LARGURA, ALTURA);
        
        // Borda vermelha (vitória!) - tripla para dar destaque
        img.setColor(new Color(220, 50, 50));
        img.drawRect(0, 0, LARGURA - 1, ALTURA - 1);
        img.drawRect(1, 1, LARGURA - 3, ALTURA - 3);
        img.drawRect(2, 2, LARGURA - 5, ALTURA - 5);
        
        // Desenha cada estatística
        int yInicial = 30;
        int espacamento = 55;
        
        desenharEstatisticaTempo(yInicial);
        desenharEstatisticaVidas(yInicial + espacamento);
        desenharEstatisticaMoedas(yInicial + espacamento * 2);
    }
    
    /**
     * Desenha a estatística do tempo de jogo.
     * 
     * @param y Posição vertical
     */
    private void desenharEstatisticaTempo(int y) {
        // Ícone de relógio grande
        desenharIconeGrande(40, y, new Color(100, 150, 255), "⏱");
        
        // Label "Tempo"
        img.setColor(new Color(200, 200, 200));
        img.drawString("Tempo da Run", 90, y + 5);
        
        // Valor do tempo
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(stats.getTempoFormatado(), 92, y + 23);
        img.setColor(new Color(150, 200, 255));
        img.drawString(stats.getTempoFormatado(), 90, y + 21);
    }
    
    /**
     * Desenha a estatística de vidas restantes.
     * 
     * @param y Posição vertical
     */
    private void desenharEstatisticaVidas(int y) {
        // Ícone de coração grande
        desenharIconeGrande(40, y, new Color(255, 80, 80), "♥");
        
        // Label "Vidas"
        img.setColor(new Color(200, 200, 200));
        img.drawString("Vidas Restantes", 90, y + 5);
        
        // Valor das vidas
        String vidasTexto = stats.getVidas() + " / " + stats.getVidaMaxima();
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(vidasTexto, 92, y + 23);
        img.setColor(new Color(255, 120, 120));
        img.drawString(vidasTexto, 90, y + 21);
        
        // Desenha corações visuais
        desenharCoracoes(220, y + 8);
    }
    
    /**
     * Desenha a estatística de moedas coletadas.
     * 
     * @param y Posição vertical
     */
    private void desenharEstatisticaMoedas(int y) {
        // Ícone de moeda grande
        desenharIconeGrande(40, y, new Color(255, 215, 0), "$");
        
        // Label "Moedas"
        img.setColor(new Color(200, 200, 200));
        img.drawString("Moedas Coletadas", 90, y + 5);
        
        // Valor das moedas
        String moedasTexto = String.valueOf(stats.getTotalMoedas());
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(moedasTexto, 92, y + 23);
        img.setColor(new Color(255, 223, 100));
        img.drawString(moedasTexto, 90, y + 21);
    }
    
    /**
     * Desenha um ícone circular grande para cada estatística.
     * 
     * @param x Posição X do centro
     * @param y Posição Y do centro
     * @param cor Cor do círculo
     * @param simbolo Símbolo a ser desenhado (⏱, ♥, $)
     */
    private void desenharIconeGrande(int x, int y, Color cor, String simbolo) {
        int tamanho = 38;
        
        // Sombra
        img.setColor(new Color(0, 0, 0, 100));
        img.fillOval(x + 3, y + 3, tamanho, tamanho);
        
        // Círculo colorido com gradiente
        img.setColor(new Color(
            Math.max(0, cor.getRed() - 50),
            Math.max(0, cor.getGreen() - 50),
            Math.max(0, cor.getBlue() - 50)
        ));
        img.fillOval(x, y, tamanho, tamanho);
        
        img.setColor(cor);
        img.fillOval(x + 1, y + 1, tamanho - 2, tamanho - 2);
        
        // Brilho interno
        img.setColor(new Color(
            Math.min(255, cor.getRed() + 80),
            Math.min(255, cor.getGreen() + 80),
            Math.min(255, cor.getBlue() + 80),
            150
        ));
        img.fillOval(x + 3, y + 3, tamanho - 6, tamanho - 6);
        
        // Borda externa
        img.setColor(new Color(
            Math.max(0, cor.getRed() - 80),
            Math.max(0, cor.getGreen() - 80),
            Math.max(0, cor.getBlue() - 80)
        ));
        img.drawOval(x, y, tamanho, tamanho);
        
        // Símbolo centralizado
        img.setColor(Color.WHITE);
        img.drawString(simbolo, x + 11, y + 25);
    }
    
    /**
     * Desenha corações visuais representando as vidas restantes.
     * 
     * @param x Posição X inicial
     * @param y Posição Y
     */
    private void desenharCoracoes(int x, int y) {
        int vidas = stats.getVidas();
        int vidaMax = stats.getVidaMaxima();
        int tamanho = 16;
        int espacamento = 20;
        
        for (int i = 0; i < vidaMax; i++) {
            int posX = x + (i * espacamento);
            
            if (i < vidas) {
                // Coração cheio (vida disponível)
                img.setColor(new Color(255, 80, 80));
                img.fillOval(posX, y, tamanho, tamanho);
                img.setColor(Color.WHITE);
                img.drawString("♥", posX + 3, y + 12);
            } else {
                // Coração vazio (vida perdida)
                img.setColor(new Color(80, 80, 80));
                img.fillOval(posX, y, tamanho, tamanho);
                img.setColor(new Color(120, 120, 120));
                img.drawString("♥", posX + 3, y + 12);
            }
        }
    }
}