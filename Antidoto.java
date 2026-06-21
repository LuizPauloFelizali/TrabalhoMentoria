import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe que representa o antídoto coletável na Fase 2.
 * 
 * O antídoto é o objetivo principal da Fase 2. Quando o jogador
 * o coleta, o desafio é completado: o cronômetro zera e fica verde,
 * indicando sucesso na missão. Este item é único e sua coleta 
 * representa a vitória na fase.
 * 
 * Utiliza uma imagem mínima para detecção de colisão enquanto
 * mantém a estética do cenário limpa.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 1.0.0 
 * @since 30.11.2025
 */
public class Antidoto extends Actor {
    
    /**
     * Construtor da classe Antidoto.
     * 
     * Inicializa o objeto com uma área de colisão mínima para 
     * detecção pelo jogador, mantendo a interface visual limpa.
     * Hitbox de 40x50 pixels para facilitar a interação.
     */
    public Antidoto() {
        GreenfootImage img = new GreenfootImage(1, 1);
        img.scale(40, 50);
        setImage(img);
    }
    
    /**
     * Processa a coleta do antídoto pelo jogador.
     * 
     * Exibe mensagem de sucesso, reproduz efeito sonoro de vitória,
     * zera o cronômetro e muda sua cor para verde (indicando conclusão),
     * e remove o antídoto do mundo. A coleta do antídoto representa
     * a vitória na Fase 2.
     * 
     * @param mensagem Sistema de mensagens para exibir feedback ao jogador
     * @param hud HUD da Fase 2 para manipular o cronômetro
     */
    public void investigarAntidoto(Mensagem mensagem, HUDFaseDois hud) {
        ControladorAudio.efeitosSonoros("coletar_moedas.wav");
        ControladorPlayer.getInstancia().antidotoColetado(true);
        mensagemColetarAntidoto(mensagem);
        zerarCronometro(hud);
        getWorld().removeObject(this);
    }
    
    /**
     * Exibe mensagem informativa sobre a coleta do antídoto.
     * 
     * Informa ao jogador que ele completou o objetivo da fase
     * e deve procurar a saída para finalizar a missão.
     * 
     * @param mensagem Sistema de mensagens do jogo
     */
    private void mensagemColetarAntidoto(Mensagem mensagem) {
        mensagem.mostrar("Você encontrou o antídoto! Procure a saída rapidamente!", 120);
    }
    
    /**
     * Zera o cronômetro e muda sua cor para verde.
     * 
     * Define o tempo restante como 0 e ativa o estado de "missão cumprida"
     * no HUD, fazendo o cronômetro ficar verde permanentemente para
     * indicar que o jogador completou o objetivo principal.
     * 
     * @param hud HUD da Fase 2 contendo o cronômetro
     */
    private void zerarCronometro(HUDFaseDois hud) {
        hud.setTempoRestante(0);
        hud.setMissaoCumprida(true);
    }
}