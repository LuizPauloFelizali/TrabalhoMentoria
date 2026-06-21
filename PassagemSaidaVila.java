import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Subclasse de 'Saida', utlilizada na fase 2 (vila), 
 * implementa os métodos necessários para a criação 
 * da mesma, pois 'Saida' é apenas uma abstração e 
 * suas subclasses, como essa, podem ser injetadas ao mapa.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 01.12.2025
 */
public class PassagemSaidaVila extends Saida {
    /**
     * Construtor da classe, passa as dimensões 
     * da hitbox por parâmetro para a classe-maãe
     */
    public PassagemSaidaVila() {
        super(40, 50);
    }
    
    /**
     * Confirma se o jogador pode mesmo acessar a saída,
     * através de um retorno que garante que o jogador
     * comprou uma arma.
     */
    @Override
    protected boolean requisitosAtendidos() {
        return ControladorPlayer.getInstancia().temArma();
    }
    
    /**
     * Interação player/passagem, para acessar a próxima tela de 
     * gameplay.
     */
    @Override
    protected void usarPassagem(Mensagem mensagem) {    
        String resposta = Greenfoot.ask("Você deseja sair da vila e lutar contra o Jason? (s/n)");
        if ("s".equalsIgnoreCase(resposta)) {
            Greenfoot.setWorld(new TelaInstrucoesFaseTres());
        }
    }
    
    /**
     * Alerta o jogador sobre a falta dos requisitos mínimos para 
     * acessar a saída.
     * 
     * @param mensagem que deverá aparecer ao jogador.
     */
    @Override
    protected void requisitosFaltando(Mensagem mensagem) {
        mensagem.mostrar("Você ainda não possui armas! Vá até a tenda do comprador e adquira a sua!", 120);
    }
}