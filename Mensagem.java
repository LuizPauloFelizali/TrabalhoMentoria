import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe responsável por gerenciar e exibir mensagens textuais no jogo com fundo estilizado.
 * 
 * Implementa um sistema de mensagens que pode exibir textos temporários
 * ou permanentes, com formatação visual incluindo fundo, bordas e etc.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class Mensagem {
    /** Duração padrão da mensagem em ciclos de act (aproximadamente 1 segundo) */
    private static final int TEMPO_MENSAGEM_PADRAO = 60;
    
    /** Posição horizontal padrão para exibição das mensagens */
    private static final int POSICAO_X_PADRAO = 540;
    
    /** Posição vertical padrão para exibição das mensagens */
    private static final int POSICAO_Y_PADRAO = 500;
    
    /** Tamanho da fonte utilizada nas mensagens */
    private static final int TAMANHO_FONTE = 20;
    
    /** Espaçamento horizontal interno da caixa de mensagem */
    private static final int PADDING_H = 20;
    
    /** Espaçamento vertical interno da caixa de mensagem */
    private static final int PADDING_V = 12;
    
    /** Referência ao mundo onde as mensagens serão exibidas */
    private World mundo;
    
    /** Contador regressivo para mensagens temporárias */
    private int contadorMensagem;
    
    /** Posição horizontal atual da mensagem */
    private int posicaoX;
    
    /** Posição vertical atual da mensagem */
    private int posicaoY;
    
    /** Actor que representa visualmente a caixa de mensagem */
    private Actor caixaMensagem;

    /**
     * Construtor padrão que inicializa o gerenciador de mensagens com posição padrão.
     * 
     * @param mundo Mundo do Greenfoot onde as mensagens serão exibidas
     */
    public Mensagem(World mundo) {
        this(mundo, POSICAO_X_PADRAO, POSICAO_Y_PADRAO);
    }
    
    /**
     * Construtor que permite definir posição customizada para as mensagens.
     * 
     * @param mundo Mundo do Greenfoot onde as mensagens serão exibidas
     * @param x Posição horizontal da mensagem no mundo
     * @param y Posição vertical da mensagem no mundo
     */
    public Mensagem(World mundo, int x, int y) {
        this.mundo = mundo;
        this.posicaoX = x;
        this.posicaoY = y;
        this.contadorMensagem = 0;
        this.caixaMensagem = null;
    }
    
    /**
     * Exibe uma mensagem temporária com duração padrão.
     * A mensagem será automaticamente removida após o tempo configurado.
     * 
     * @param texto Texto a ser exibido na mensagem
     */
    public void mostrar(String texto) {
        mostrar(texto, TEMPO_MENSAGEM_PADRAO);
    }

    /**
     * Exibe uma mensagem temporária com duração customizada.
     * 
     * @param texto Texto a ser exibido na mensagem
     * @param duracao Duração da exibição em ciclos de act
     */
    public void mostrar(String texto, int duracao) {
        exibirComFundo(texto);
        contadorMensagem = duracao;
    }
    
    /**
     * Exibe uma mensagem permanente que não será removida automaticamente.
     * A mensagem permanecerá até que limpar() seja chamado manualmente.
     * 
     * @param texto Texto a ser exibido na mensagem
     */
    public void mostrarPermanente(String texto) {
        exibirComFundo(texto);
        contadorMensagem = 0;
    }
    
    /**
     * Cria e exibe visualmente a mensagem com fundo estilizado.
     * 
     * @param texto Texto a ser renderizado na caixa de mensagem
     */
    private void exibirComFundo(String texto) {
        // Remove a caixa anterior se existir
        removerCaixaAtual();
        
        // Estima o tamanho do texto para dimensionar o fundo
        GreenfootImage temp = new GreenfootImage(texto, TAMANHO_FONTE, Color.WHITE, new Color(0, 0, 0, 0));
        int larguraTexto = temp.getWidth();
        int alturaTexto = temp.getHeight();
        
        // Calcula dimensões do fundo considerando o padding
        int larguraFundo = larguraTexto + (PADDING_H * 2);
        int alturaFundo = alturaTexto + (PADDING_V * 2);
        GreenfootImage fundoImagem = new GreenfootImage(larguraFundo, alturaFundo);
        
        // Desenha o fundo preto sólido
        fundoImagem.setColor(Color.BLACK);
        fundoImagem.fill();
        
        // Adiciona borda dupla para efeito visual elegante
        fundoImagem.setColor(Color.DARK_GRAY);
        fundoImagem.drawRect(0, 0, larguraFundo - 1, alturaFundo - 1);
        fundoImagem.drawRect(1, 1, larguraFundo - 3, alturaFundo - 3);
        
        fundoImagem.setColor(Color.WHITE);
        fundoImagem.drawRect(2, 2, larguraFundo - 5, alturaFundo - 5);
        
        // Renderiza o texto centralizado no fundo
        fundoImagem.setColor(Color.WHITE);
        fundoImagem.drawString(texto, PADDING_H, alturaTexto + PADDING_V - 3);
        
        // Cria um Actor temporário para exibir a caixa de mensagem
        caixaMensagem = new Actor() {
             {
                setImage(fundoImagem);
            }
        };
        
        // Adiciona a caixa de mensagem ao mundo na posição especificada
        mundo.addObject(caixaMensagem, posicaoX, posicaoY);
    }
    
    /**
     * Remove a caixa de mensagem atual do mundo, se existir.
     */
    private void removerCaixaAtual() {
        if (caixaMensagem != null && caixaMensagem.getWorld() != null) {
            mundo.removeObject(caixaMensagem);
            caixaMensagem = null;
        }
    }
    
    /**
     * Limpa imediatamente a mensagem atual, removendo-a do mundo.
     */
    public void limpar() {
        removerCaixaAtual();
        contadorMensagem = 0;
    }
    
    /**
     * Atualiza o estado das mensagens temporárias.
     * 
     * Este método deve ser chamado a cada ciclo do act() para garantir
     * que mensagens temporárias sejam removidas após seu tempo expirar.
     */
    public void atualizar() {
        if (contadorMensagem > 0) {
            contadorMensagem--;
            if (contadorMensagem == 0) {
                limpar();
            }
        }
    }
    
    /**
     * Verifica se atualmente há uma mensagem sendo exibida no mundo.
     * 
     * @return true se há uma mensagem visível, false caso contrário
     */
    public boolean estaExibindo() {
        return contadorMensagem > 0;
    }
    
    /**
     * Altera a posição onde as mensagens serão exibidas.
     * 
     * @param x Nova posição horizontal no mundo
     * @param y Nova posição vertical no mundo
     */
    public void setPosicao(int x, int y) {
        this.posicaoX = x;
        this.posicaoY = y;
    }
}