import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Subclasse de 'Saida', utlilizada na fase 2, 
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
public class PassagemSecreta extends Saida {
    /**
     * Construtor da classe, passa as dimensões 
     * da hitbox por parâmetro para a classe-maãe
     */
    public PassagemSecreta() {
        super(40, 50);
    }
    
    /**
     * Confirma se o jogador pode mesmo acessar a saída,
     * através de um retorno que garante que o jogador
     * em algum momento tomou o antídoto.
     */
    @Override
    protected boolean requisitosAtendidos() {
        return ControladorPlayer.getInstancia().getAntidoto();
    }
    
    /**
     * Interação player/passagem, para acessar a próxima tela de 
     * gameplay.
     */
    @Override
    protected void usarPassagem(Mensagem mensagem) {    
        if(requisitosAtendidos()) {
            String resposta = Greenfoot.ask("Você encontrou uma passagem secreta! Deseja entrar? (s/n)");
            if ("s".equalsIgnoreCase(resposta)) {
                Greenfoot.setWorld(new TelaInstrucoesVila());
            }
        } else {
            requisitosFaltando(mensagem);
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
        mensagem.mostrar("Você ainda não tomou o antídoto! Procure-o já!", 120);
    }
}