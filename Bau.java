import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
/**
 * Classe que representa o baú contendo a chave necessária para escapar da casa.
 * 
 * Implementa o sistema de enigma do jogo. O jogador precisa descobrir
 * a senha correta através das pistas espalhadas pela casa para obter
 * a chave que abre a porta de fuga.
 * 
 * Herda de ItemInterativo para funcionalidades comuns de interação.
 * 
 * @author FOX³ 
 * - Juliano Vieira Goulart
 * - Luiz Paulo Selvati Fonseca Felizali
 * - Karol Guimarães Souza de Miranda
 * @version 2.0.0 
 * @since 12.11.2025
 */
public class Bau extends ItemInterativo {
    
    /** Indica se ainda há uma chave dentro do baú */
    private boolean cofreTemChave = true;
    
    /**
     * Construtor da classe Bau.
     * 
     * Inicializa o baú com uma hitbox de 40x50 pixels.
     */
    public Bau() {
        super(40, 50);
    }
    
    /**
     * Implementação do método abstrato da classe ItemInterativo.
     * Gerencia a interação completa com o baú.
     * 
     * Verifica se a chave já foi coletada, solicita a senha ao jogador,
     * valida a resposta e, se correta, permite coletar a chave.
     * 
     * @param mensagem Sistema de mensagens para exibir feedback ao jogador
     */
    @Override
    public void investigar(Mensagem mensagem) {
        if (!cofreTemChave) {
            mensagem.mostrar("Você já coletou! Procure pela saída se não quiser virar comida de porcos!");
            return;
        }
        
        String senha = Greenfoot.ask("Você encontrou um baú velho e empoeirado, mas precisa de uma senha para abrí-lo.\n\nDigite a senha:");
        
        if (senha != null && senha.equalsIgnoreCase("lobisomem")) {
            abrirBau();
        } else {
            mensagem.mostrar("Você errou! Tente novamente e preste muita atenção nas pistas!");
        }
    }
    
    /**
     * Abre o baú e permite ao jogador coletar a chave.
     * 
     * Exibe diálogo de confirmação e, se o jogador confirmar,
     * adiciona a chave ao inventário através do ControladorPlayer.
     */
    private void abrirBau() {
        String resposta = Greenfoot.ask("O baú foi aberto! Você encontrou uma chave.\n\nDeseja pegar? (s/n)");
        
        if (resposta != null && resposta.equalsIgnoreCase("s")) {
            ControladorPlayer.getInstancia().chaveColetada(true);
            cofreTemChave = false;
        }
    }
}