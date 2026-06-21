import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * HUD específico para a Fase 2.
 * 
 * Exibe vidas, moedas e um timer com contagem regressiva.
 * O timer pisca nos últimos 30 segundos (vermelho -> cinza).
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 30.11.2025
 */
public class HUDFaseDois extends HUD {
    /** Tempo inicial da fase em segundos */
    private int tempoInicial;

    /** Tempo restante em segundos */
    private int tempoRestante;

    /** Contador de frames para atualização do timer */
    private int frameCount;

    /** Indica se a missão foi cumprida (antídoto coletado) */
    private boolean missaoCumprida;

    /**
     * Construtor do HUD da Fase 2.
     * 
     * @param tempoSegundos Tempo inicial da fase em segundos
     */
    public HUDFaseDois(int tempoSegundos) {
        super();
        this.tempoInicial = tempoSegundos;
        this.tempoRestante = tempoSegundos;
        this.frameCount = 0;
        this.missaoCumprida = false;
    }

    /**
     * Atualiza a interface do HUD da Fase 2.
     * Exibe vidas (esquerda), moedas (centro) e timer (direita).
     * Atualiza o timer a cada segundo (60 frames).
     */
    @Override
    protected void atualizar() {
        // Atualiza timer apenas se a missão não foi cumprida
        if (!missaoCumprida) {
            frameCount++;
            if (frameCount >= 60 && tempoRestante > 0) {
                tempoRestante--;
                frameCount = 0;
            }
        }

        img = new GreenfootImage(270, ALTURA_HUD);

        // Fundo totalmente transparente
        img.setColor(COR_FUNDO);
        img.fill();

        // Desenha elementos nas posições da fase 2
        desenharVidas(10);                          // Esquerda
        desenharMoedas(90);                         // Centro
        desenharTimerFase2(170, tempoRestante);     // Direita (substitui a chave)

        setImage(img);
    }

    /**
     * Desenha o timer específico da Fase 2.
     * Sempre vermelho, pisca quando <= 30 segundos.
     * 
     * @param x Posição X do centro do círculo
     * @param segundos Tempo restante em segundos
     */
    private void desenharTimerFase2(int x, int segundos) {
        // Determina se deve piscar ou se está verde (missão cumprida)
        boolean deveExibir = true;

        if (missaoCumprida) {
            // VERDE - Missão cumprida!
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

            // Emoji check/sucesso centralizado
            img.setColor(Color.WHITE);
            img.drawString("✓", x + 8, 30);

        } else {
            // Lógica normal: vermelho que pisca
            if (segundos <= 30) {
                // Pisca a cada 30 frames (meio segundo)
                deveExibir = (frameCount / 15) % 2 == 0;
            }

            if (deveExibir) {
                // Vermelho normal
                // Sombra
                img.setColor(new Color(0, 0, 0, 80));
                img.fillOval(x + 2, 15, 26, 26);

                // Círculo com gradiente
                img.setColor(new Color(220, 50, 50));
                img.fillOval(x, 12, 26, 26);
                img.setColor(new Color(255, 80, 80));
                img.fillOval(x + 1, 13, 24, 24);

                // Brilho interno
                img.setColor(new Color(255, 120, 120, 150));
                img.drawOval(x + 2, 14, 22, 22);

                // Borda externa
                img.setColor(new Color(150, 30, 30));
                img.drawOval(x, 12, 26, 26);

                // Emoji relógio centralizado (ajustado Y para 30)
                img.setColor(Color.WHITE);
                img.drawString("⏱", x + 6, 30);

            } else {
                // Cinza (estado piscando)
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

                // Emoji relógio apagado centralizado (ajustado Y para 30)
                img.setColor(new Color(100, 100, 110, 180));
                img.drawString("⏱", x + 6, 30);
            }
        }

        // Formata tempo (MM:SS ou M:SS)
        int minutos = segundos / 60;
        int segs = segundos % 60;
        String tempo = String.format("%d:%02d", minutos, segs);

        // Posição do texto - mesma lógica da Fase 1
        int xTexto = x + 32;

        // Número do tempo com sombra (EXATAMENTE como na Fase 1)
        img.setColor(new Color(0, 0, 0, 120));
        img.drawString(tempo, xTexto, 29);
        img.setColor(Color.WHITE);
        img.drawString(tempo, xTexto - 1, 28);
    }

    /**
     * Retorna o tempo restante em segundos.
     * 
     * @return Tempo restante
     */
    public int getTempoRestante() {
        return tempoRestante;
    }

    /**
     * Define um novo tempo restante.
     * Útil para pausar/retomar o jogo.
     * 
     * @param segundos Novo tempo em segundos
     */
    public void setTempoRestante(int segundos) {
        this.tempoRestante = segundos;
        this.frameCount = 0;
    }

    /**
     * Verifica se o tempo acabou.
     * 
     * @return true se o tempo chegou a zero
     */
    public boolean tempoEsgotado() {
        return tempoRestante <= 0;
    }

    /**
     * Verifica se o jogador deve morrer por tempo esgotado.
     * 
     * Retorna true apenas se o tempo acabou E o antídoto não foi coletado,
     * indicando que o jogador falhou na missão.
     * 
     * @return true se deve processar Game Over por tempo
     */
    public boolean deveMorrerPorTempo() {
        return tempoEsgotado() && !missaoCumprida;
    }

    /**
     * Reinicia o timer para o tempo inicial.
     */
    public void reiniciarTimer() {
        this.tempoRestante = tempoInicial;
        this.frameCount = 0;
    }

    /**
     * Define o estado de missão cumprida.
     * 
     * Quando ativado, o cronômetro para de contar e fica verde,
     * indicando que o jogador coletou o antídoto com sucesso.
     * 
     * @param cumprida true para ativar o estado de vitória
     */
    public void setMissaoCumprida(boolean cumprida) {
        this.missaoCumprida = cumprida;
    }

    /**
     * Verifica se a missão foi cumprida.
     * 
     * @return true se o antídoto foi coletado
     */
    public boolean isMissaoCumprida() {
        return missaoCumprida;
    }
}