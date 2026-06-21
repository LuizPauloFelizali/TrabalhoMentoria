import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa o botão de retorno ao menu principal.
 * 
 * Este botão é exibido na tela de vitória (TelaEscapou) e permite que
 * o jogador retorne ao menu inicial após completar o jogo. Implementa
 * feedback visual ao passar o mouse (hover) aumentando levemente de tamanho.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 12.11.2025
 */
public class Botao extends Actor {
    /** Escala de redimensionamento do botão (20% do tamanho original) */
    protected double escalaBotao = 0.2;

    /** Fator de ampliação do botão ao passar o mouse (110% do tamanho normal) */
    private static final double ESCALA_HOVER = 1.1;

    /** Imagem do botão em estado normal (sem hover) */
    protected GreenfootImage imagemNormal;

    /** Imagem do botão quando o mouse está sobre ele (10% maior) */
    protected GreenfootImage imagemMouseSobre;

    /** Indica se o mouse está atualmente sobre o botão */
    private boolean mouseSobre = false;

    private String nomeArquivoImagem;

    /**
     * Construtor da classe Botao.
     * 
     * Inicializa o botão recebendo o arquivo da imagem
     * por parâmetro e preparando as versões
     * normal e hover (com mouse sobre) do botão.
     * 
     * @param nome do arquivo que contem a imagem.
     */
    public Botao(String nomeArquivoImagem) {
        this.nomeArquivoImagem = nomeArquivoImagem;
        imagemNormal = new GreenfootImage(nomeArquivoImagem);
        prepararImagens();
    }

    /**
     * Prepara as imagens do botão em seus diferentes estados visuais.
     * 
     * Redimensiona a imagem original para 20% do tamanho e cria uma
     * versão ampliada (110% do tamanho redimensionado) para o efeito
     * hover quando o mouse passar sobre o botão.
     */
    private void prepararImagens() {
        int novaLargura = (int)(imagemNormal.getWidth() * escalaBotao);
        int novaAltura = (int)(imagemNormal.getHeight() * escalaBotao);
        imagemNormal.scale(novaLargura, novaAltura);
        imagemMouseSobre = new GreenfootImage(imagemNormal);
        imagemMouseSobre.scale((int)(novaLargura * ESCALA_HOVER), (int)(novaAltura * ESCALA_HOVER));
        setImage(imagemNormal);
    }

    /**
     * Método act() executado continuamente.
     * 
     * Monitora os eventos do mouse para:
     * - Aplicar efeito visual quando o mouse entra no botão
     * - Remover efeito visual quando o mouse sai do botão
     * - Executar ação de retorno ao menu quando o botão é clicado
     */
    public void act() {
        detectarHover();
        if (Greenfoot.mouseMoved(null) && !Greenfoot.mouseMoved(this)) {
            if (mouseSobre) {
                mouseSobre = false;
                setImage(imagemNormal);
            }
        }
    }

    public void detectarHover() {
        if (Greenfoot.mouseMoved(this)) {
            if (!mouseSobre) {
                mouseSobre = true;
                setImage(imagemMouseSobre);
            }
        }
    }

    public void checarClick(World mundo) {
        if(Greenfoot.mouseClicked(this)) {
            Greenfoot.setWorld(mundo);
        }
    }
}