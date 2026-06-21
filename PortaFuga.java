import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Classe que representa a porta de fuga final do jogo.
 * 
 * Atua como um ponto de interação invisível com hitbox ampliada (40x50 pixels)
 * para facilitar a interação do jogador. A porta permanece visualmente invisível
 * mas possui uma área de colisão generosa que permite ao jogador encontrá-la
 * e interagir mais facilmente no cenário.
 * 
 * @author FOX³
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0
 * @since 12.11.2025
 */
public class PortaFuga extends Saida {
    /**
     * Construtor da classe, passa as dimensões 
     * da hitbox por parâmetro para a classe-maãe
     */
    public PortaFuga() {
        super(40, 50); 
    }

    /**
     * Confirma se o jogador pode mesmo acessar a saída,
     * através de um retorno que garante que o jogador
     * possui a chave.
     */
    protected boolean requisitosAtendidos() {
        return ControladorPlayer.getInstancia().getChave();
    }

    /**
     * Interação player/porta, para acessar a próxima tela de 
     * gameplay.
     */
    protected void usarPassagem(Mensagem mensagem) {
        String resposta = Greenfoot.ask("Porta destrancada! Fugir? (s/n)");
        if ("s".equalsIgnoreCase(resposta)) {
            Greenfoot.setWorld(new TelaFuga());
        }
    }

    /**
     * Alerta o jogador sobre a falta dos requisitos mínimos para 
     * acessar a saída.
     * 
     * @param mensagem que deverá aparecer ao jogador.
     */
    protected void requisitosFaltando(Mensagem mensagem) {
        mensagem.mostrar("Porta trancada! Encontre a chave.", 120);
    }
}