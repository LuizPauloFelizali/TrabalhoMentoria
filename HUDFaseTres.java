import greenfoot.*;

/**
 * HUD específico para a Fase 3 - Boss Fight.
 * 
 * Exibe vidas do jogador, moedas e a barra de vida do boss final.
 * A barra de vida é exibida de forma proeminente para mostrar o
 * progresso da batalha contra o Sequestrador.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 03.12.2025
 */
public class HUDFaseTres extends HUD {
    
    /** Largura da barra de vida do boss */
    private static final int LARGURA_BARRA = 200;
    
    /** Altura da barra de vida do boss */
    private static final int ALTURA_BARRA = 20;
    
    /** Referência ao boss para acessar sua vida */
    private Boss boss;
    
    /**
     * Construtor do HUD da Fase 3.
     * 
     * @param boss Referência ao boss para monitorar sua vida
     */
    public HUDFaseTres(Boss boss) {
        super();
        this.boss = boss;
    }
    
    /**
     * Atualiza a interface do HUD da Fase 3.
     * 
     * Exibe vidas (esquerda), moedas (centro) e barra de vida do boss (direita).
     * A barra de vida é uma representação visual da saúde restante do boss.
     */
    @Override
    protected void atualizar() {
        // CRIA UMA NOVA IMAGEM A CADA FRAME (evita sobreposição)
        // Largura maior para acomodar a barra de vida
        img = new GreenfootImage(450, ALTURA_HUD);
        
        // Fundo totalmente transparente
        img.setColor(COR_FUNDO);
        img.fill();
        
        // Desenha elementos nas posições da fase 3
        desenharVidas(10);           // Esquerda
        desenharBarraVidaBoss(220);  // Direita (substitui chave/timer)
        
        setImage(img);
    }
    
    /**
     * Desenha a barra de vida do boss.
     * 
     * A barra possui:
     * - Título "BOSS"
     * - Barra de fundo (cinza escuro)
     * - Barra de vida (vermelha, proporcional à vida atual)
     * - Texto com HP numérico (ex: "75/100")
     * - Efeitos visuais (bordas, sombras)
     * 
     * @param x Posição X inicial da barra
     */
    private void desenharBarraVidaBoss(int x) {
        int y = 12;
        
        // Verifica se o boss ainda existe
        if (boss == null || !boss.estaVivo()) {
            desenharBossDerrotado(x, y);
            return;
        }
        
        // Calcula a largura da barra de vida atual
        int vidaAtual = boss.getVidaAtual();
        int vidaMaxima = boss.getVidaMaxima();
        int larguraVida = (vidaAtual * LARGURA_BARRA) / vidaMaxima;
        
        // Título "BOSS"
        img.setColor(Color.WHITE);
        
        img.drawString("BOSS", x, y + 10);
        
        // Sombra da barra
        img.setColor(new Color(0, 0, 0, 80));
        img.fillRect(x + 2, y + 15, LARGURA_BARRA, ALTURA_BARRA);
        
        // Barra de fundo (cinza escuro)
        img.setColor(new Color(40, 40, 40));
        img.fillRect(x, y + 13, LARGURA_BARRA, ALTURA_BARRA);
        
        // Barra de vida (vermelho, muda tom conforme vida)
        Color corVida = obterCorVida(vidaAtual, vidaMaxima);
        img.setColor(corVida);
        img.fillRect(x + 2, y + 15, larguraVida - 4, ALTURA_BARRA - 4);
        
        // Efeito de brilho na barra
        img.setColor(new Color(255, 255, 255, 50));
        img.fillRect(x + 2, y + 15, larguraVida - 4, (ALTURA_BARRA - 4) / 3);
        
        // Borda externa da barra
        img.setColor(new Color(200, 200, 200));
        img.drawRect(x, y + 13, LARGURA_BARRA, ALTURA_BARRA);
        
        // Borda interna (detalhe)
        img.setColor(new Color(60, 60, 60));
        img.drawRect(x + 1, y + 14, LARGURA_BARRA - 2, ALTURA_BARRA - 2);
        
        // Texto com HP numérico
        String textoHP = vidaAtual + "/" + vidaMaxima;
        
        // Centraliza o texto na barra
        int larguraTexto = textoHP.length() * 6;
        int xTexto = x + (LARGURA_BARRA / 2) - (larguraTexto / 2);
        
        // Sombra do texto
        img.setColor(new Color(0, 0, 0, 200));
        img.drawString(textoHP, xTexto + 1, y + 28);
        
        // Texto HP
        img.setColor(Color.WHITE);
        img.drawString(textoHP, xTexto, y + 27);
    }
    
    /**
     * Desenha mensagem quando o boss foi derrotado.
     * 
     * @param x Posição X
     * @param y Posição Y
     */
    private void desenharBossDerrotado(int x, int y) {
        // Título "BOSS"
        img.setColor(new Color(100, 100, 100));

        img.drawString("BOSS", x, y + 10);
        
        // Barra vazia
        img.setColor(new Color(40, 40, 40));
        img.fillRect(x, y + 13, LARGURA_BARRA, ALTURA_BARRA);
        
        // Borda
        img.setColor(new Color(100, 100, 100));
        img.drawRect(x, y + 13, LARGURA_BARRA, ALTURA_BARRA);
        
        // Texto "DERROTADO"
        
        img.setColor(new Color(100, 255, 100));
        img.drawString("DERROTADO!", x + 60, y + 27);
    }
    
    /**
     * Determina a cor da barra de vida baseada na porcentagem.
     * 
     * - Verde: > 60% de vida
     * - Amarelo: 30-60% de vida
     * - Vermelho: < 30% de vida
     * 
     * @param vidaAtual Vida atual do boss
     * @param vidaMaxima Vida máxima do boss
     * @return Cor apropriada para a barra
     */
    private Color obterCorVida(int vidaAtual, int vidaMaxima) {
        int porcentagem = (vidaAtual * 100) / vidaMaxima;
        
        if (porcentagem > 60) {
            // Verde
            return new Color(60, 200, 60);
        } else if (porcentagem > 30) {
            // Amarelo/Laranja
            return new Color(220, 180, 0);
        } else {
            // Vermelho
            return new Color(220, 50, 50);
        }
    }
    
    /**
     * Retorna a referência ao boss.
     * 
     * @return Referência ao boss atual
     */
    public Boss getBoss() {
        return boss;
    }
}