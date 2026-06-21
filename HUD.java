import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe base para o HUD (Head-Up Display) do jogo.
 * 
 * Define a estrutura comum e métodos auxiliares para renderização
 * de elementos visuais do HUD. Classes derivadas sobrescrevem o
 * método atualizar() para implementar elementos específicos de cada fase.
 * 
 * Esta classe pode ser usada diretamente ou estendida.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public class HUD extends Actor {
    /** Largura total do HUD em pixels */
    protected static final int LARGURA_HUD = 220;
    
    /** Altura total do HUD em pixels */
    protected static final int ALTURA_HUD = 45;
    
    /** Cor de fundo do HUD (totalmente transparente) */
    protected static final Color COR_FUNDO = new Color(0, 0, 0, 0);
    
    /** Imagem do HUD */
    protected GreenfootImage img;

    /**
     * Construtor da classe base HUD.
     * Inicializa a imagem base.
     */
    public HUD() {
        img = new GreenfootImage(LARGURA_HUD, ALTURA_HUD);
        atualizar();
    }

    /**
     * Método act() executado continuamente pelo Greenfoot.
     * Atualiza o HUD a cada frame.
     */
    public void act() {
        atualizar();
    }

    /**
     * Atualiza a interface do HUD.
     * Este método pode ser sobrescrito pelas subclasses para
     * implementar comportamentos específicos de cada fase.
     * 
     * Implementação padrão: exibe vidas, moedas e chave.
     */
    protected void atualizar() {
        // CRIA UMA NOVA IMAGEM A CADA FRAME (evita sobreposição)
        img = new GreenfootImage(LARGURA_HUD, ALTURA_HUD);
        
        // Fundo totalmente transparente
        img.setColor(COR_FUNDO);
        img.fill();
        
        // Layout padrão: vidas, moedas e chave
        desenharVidas(10);
        desenharMoedas(90);
        
        setImage(img);
    }

    /**
     * Desenha o indicador de vidas na posição especificada.
     * 
     * @param x Posição X do centro do círculo
     */
    protected void desenharVidas(int x) {
        // Sombra do círculo
        img.setColor(new Color(0, 0, 0, 80));
        img.fillOval(x + 2, 15, 26, 26);
        
        // Círculo vermelho com gradiente simulado
        img.setColor(new Color(220, 50, 50));
        img.fillOval(x, 12, 26, 26);
        img.setColor(new Color(255, 80, 80));
        img.fillOval(x + 1, 13, 24, 24);
        
        // Borda interna brilhante
        img.setColor(new Color(255, 120, 120, 150));
        img.drawOval(x + 2, 14, 22, 22);
        
        // Borda externa escura
        img.setColor(new Color(150, 30, 30));
        img.drawOval(x, 12, 26, 26);
        
        // Coração centralizado
        img.setColor(Color.WHITE);
        img.drawString("♥", x + 7, 29);
        
        // Número de vidas com sombra
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(String.valueOf(ControladorPlayer.getInstancia().getVidas()), x + 32, 29);
        img.setColor(Color.WHITE);
        img.drawString(String.valueOf(ControladorPlayer.getInstancia().getVidas()), x + 31, 28);
    }

    /**
     * Desenha o indicador de moedas na posição especificada.
     * 
     * @param x Posição X do centro do círculo
     */
    protected void desenharMoedas(int x) {
        // Sombra
        img.setColor(new Color(0, 0, 0, 80));
        img.fillOval(x + 2, 15, 26, 26);
        
        // Círculo dourado com gradiente
        img.setColor(new Color(200, 150, 0));
        img.fillOval(x, 12, 26, 26);
        img.setColor(new Color(255, 215, 0));
        img.fillOval(x + 1, 13, 24, 24);
        
        // Brilho interno
        img.setColor(new Color(255, 240, 150, 150));
        img.drawOval(x + 2, 14, 22, 22);
        
        // Borda externa
        img.setColor(new Color(160, 120, 0));
        img.drawOval(x, 12, 26, 26);
        
        // Símbolo $ centralizado
        img.setColor(new Color(150, 110, 0));
        img.drawString("$", x + 7, 29);
        
        // Número de moedas com sombra
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(String.valueOf(ControladorPlayer.getInstancia().getMoedas()), x + 32, 29);
        img.setColor(Color.WHITE);
        img.drawString(String.valueOf(ControladorPlayer.getInstancia().getMoedas()), x + 31, 28);
    }

    /**
     * Desenha o indicador de chave na posição especificada.
     * 
     * @param x Posição X do centro do círculo
     */
    protected void desenharChave(int x) {
        if (ControladorPlayer.getInstancia().getChave()) {
            // CHAVE COLETADA - Verde brilhante
            
            // Sombra
            img.setColor(new Color(0, 0, 0, 80));
            img.fillOval(x + 2, 15, 26, 26);
            
            // Círculo verde com gradiente
            img.setColor(new Color(60, 200, 60));
            img.fillOval(x, 12, 26, 26);
            img.setColor(new Color(100, 255, 100));
            img.fillOval(x + 1, 13, 24, 24);
            
            // Brilho interno
            img.setColor(new Color(180, 255, 180, 150));
            img.drawOval(x + 2, 14, 22, 22);
            
            // Borda externa
            img.setColor(new Color(40, 150, 40));
            img.drawOval(x, 12, 26, 26);
            
            // Emoji chave centralizado
            img.setColor(Color.WHITE);
            img.drawString("🔑", x + 5, 29);
            
        } else {
            // SEM CHAVE - Cinza apagado
            
            // Sombra
            img.setColor(new Color(0, 0, 0, 60));
            img.fillOval(x + 2, 15, 26, 26);
            
            // Círculo cinza
            img.setColor(new Color(50, 50, 60));
            img.fillOval(x, 12, 26, 26);
            img.setColor(new Color(70, 70, 80));
            img.fillOval(x + 1, 13, 24, 24);
            
            // Borda externa
            img.setColor(new Color(40, 40, 50));
            img.drawOval(x, 12, 26, 26);
            
            // Emoji chave apagado centralizado
            img.setColor(new Color(100, 100, 110, 180));
            img.drawString("🔑", x + 5, 29);
        }
    }

    /**
     * Desenha um timer na posição especificada.
     * 
     * @param x Posição X do centro do círculo
     * @param segundos Tempo restante em segundos
     */
    protected void desenharTimer(int x, int segundos) {
        // Determina cor baseada no tempo restante
        Color corCirculo, corBrilho, corBorda;
        if (segundos > 60) {
            // Verde - tempo confortável
            corCirculo = new Color(60, 200, 60);
            corBrilho = new Color(100, 255, 100);
            corBorda = new Color(40, 150, 40);
        } else if (segundos > 30) {
            // Amarelo - atenção
            corCirculo = new Color(200, 200, 60);
            corBrilho = new Color(255, 255, 100);
            corBorda = new Color(150, 150, 40);
        } else {
            // Vermelho - urgência
            corCirculo = new Color(220, 50, 50);
            corBrilho = new Color(255, 80, 80);
            corBorda = new Color(150, 30, 30);
        }
        
        // Sombra
        img.setColor(new Color(0, 0, 0, 80));
        img.fillOval(x + 2, 15, 26, 26);
        
        // Círculo com gradiente
        img.setColor(corCirculo);
        img.fillOval(x, 12, 26, 26);
        img.setColor(corBrilho);
        img.fillOval(x + 1, 13, 24, 24);
        
        // Brilho interno
        img.setColor(new Color(corBrilho.getRed(), corBrilho.getGreen(), corBrilho.getBlue(), 150));
        img.drawOval(x + 2, 14, 22, 22);
        
        // Borda externa
        img.setColor(corBorda);
        img.drawOval(x, 12, 26, 26);
        
        // Emoji relógio centralizado
        img.setColor(Color.WHITE);
        img.drawString("⏱", x + 5, 29);
        
        // Formata tempo (MM:SS)
        int minutos = segundos / 60;
        int segs = segundos % 60;
        String tempo = String.format("%d:%02d", minutos, segs);
        
        // Tempo com sombra
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(tempo, x + 32, 29);
        img.setColor(Color.WHITE);
        img.drawString(tempo, x + 31, 28);
    }
}