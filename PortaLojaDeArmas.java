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
public class PortaLojaDeArmas extends Saida {
    /**
     * Construtor da classe, passa as dimensões 
     * da hitbox por parâmetro para a classe-maãe
     */
    public PortaLojaDeArmas() {
        super(40, 50); 
    }

    /**
     * Garante que o jogador pode acessar a porta.
     */
    protected boolean requisitosAtendidos() {
        return true;
    }

    /**
     * Interação player/porta, para acessar a próxima tela de 
     * gameplay.
     */
    protected void usarPassagem(Mensagem mensagem) {
        String resposta = Greenfoot.ask("Deseja entrar na loja? (s/n)");
        if ("s".equalsIgnoreCase(resposta)) {
            Greenfoot.setWorld(new TelaLoja());
        }
    }

    /**
     * Alerta o jogador sobre a falta dos requisitos mínimos para 
     * acessar a saída. (No caso, não há mensagem)
     * 
     * @param mensagem que deverá aparecer ao jogador.
     */
    protected void requisitosFaltando(Mensagem mensagem) {
        mensagem.mostrar("", 0);
    }
}