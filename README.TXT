TRABALHO DE IPOO - ENTREGA FINAL

Nome do jogo:

Integrantes do grupo que realmente contribuíram no trabalho:
- Juliano Vieira Goulart
- Karol Guimarães Souza de Miranda 
- Luiz Paulo Selvati Fonseca Felizali

Escreva abaixo de cada Requisito se ele foi atendido no projeto ou não.

REQUISITOS DE JOGABILIDADE

J4.1 Deve existir um mundo, que podemos chamar de tela inicial, que mostra o nome do jogo e instruções de como jogar.
R.: Ok! Dividido em duas telas, 'TelaStart' e 'TelaInstrucoes'.

J4.2 Deve existir um mundo que é a primeira fase do jogo.
R.: Ok! 'MapaCasa'.

J4.3 Deve ser possível terminar o jogo com vitória ou derrota e isso deve ser informado de alguma forma para o jogador.
R.: Ok! O jogador pode morrer durante o jogo (derrota), ou vencer o conjunto de todas as fases!

J4.4 Deve existir um ator que é controlado pelo jogador.
R.: Ok! 'Player'

J4.5 Devem existir pelo menos dois tipos de atores que representam inimigos que precisem ser atacados ou evitados.
R.: Ok! 'Sequestrador', 'Fantasma', 'Zumbi' e 'Boss'(sequestrador armado).

J4.6 Deve existir pelo menos um tipo de ator que representa um item que o jogador poderá coletar no jogo.
R.: Ok! 'Moedas', 'Antidoto', além das armas e as vidas (na loja).

J4.7 Deve existir pelo menos um tipo de ator que representa um obstáculo para o jogador.
R.: Ok! 'Parede' e 'Pedra'.

J4. Deve existir alguma forma de pontuação e deve ser possível que o jogador vença o jogo com diferentes pontuações. A pontuação deve aparecer na tela do jogo durante toda a partida.
R.: Ok! Moedas e vidas, elas aparecem de forma variada durante a execução do jogo.

J4.9 O jogo deve ter sons de efeitos sonoros e deve usar, pelo menos, três arquivos de áudio diferentes.
R.: Ok!

J4.10 O jogo deve ter som de fundo (pelo menos um).
R.: Ok!

J5.1 A tela inicial feita na primeira entrega será dividida em dois mundos: tela inicial e tela de instruções. Através da tela inicial deve ser possível disparar o início do jogo ou disparar a tela com as instruções do jogo.
R.: Evitamos possibilitar disparar o jogo sem passar pela tela de instruções, pois o jogo é extremamente complexo e a tela de instruções é fundamental.

J5.2 Deve existir um mundo que é a segunda fase do jogo.
R.: Ok! 'MapaFaseDois'.

J5.3 Deve existir um mundo que é a terceira fase do jogo e que tenha um ator que é o inimigo final a ser derrotado (chefão).
R.: Ok! 'MapaFaseTres'.

J5.4 Deve existir pelo menos mais um tipo de ator (além dos dois da primeira entrega) que representam inimigos que precisem ser atacados ou evitados (sem contar o chefão).
R.: Ok! 'Zumbi'.

J5.5 Deve existir pelo menos mais dois tipos de atores que representam itens que o jogador poderá coletar no jogo (além do item da primeira entrega).
R.: Ok! 'Antidoto' e as armas.

J5.6 Deve existir pelo menos mais um tipo de ator que representa um obstáculo para o jogador (além do obstáculo da primeira entrega). Poderia ser, por exemplo, ser uma parede, uma pedra, uma armadilha, etc.
R.: Ok! 'Pedra'.

J5.7 O jogo deve usar pelo menos mais dois arquivos de áudio, além dos usados na primeira entrega.
R.: Ok! 

J5.8 Deve existir um mundo que aparece ao final do jogo e que mostre se o jogador venceu ou perdeu (vitória ou game over). Nele devem ser exibidos os pontos obtidos pelo jogador em cada fase, e no total e o que tempo durou a partida. Deve ser possível reiniciar o jogo sem que o usuário tenha que pressionar o botão “Executar” (ou “Run”) do Greenfoot.
R.: Ok! 'TelaVitoria' ou 'TelaGameOver'.
 

REQUISITOS DE IMPLEMENTAÇÃO

I4.1 O trabalho deve usar corretamente os conceitos de Classes, Objetos e Encapsulamento.
R.: Ok!

I4.2 O trabalho deve usar corretamente os conceitos de Abstração e Modularização.
R.: Ok!

I4.3 O trabalho deve usar corretamente os conceitos de atributos, variáveis locais e parâmetros.
R.: Ok!

I4.4 O trabalho deve usar corretamente os conceitos de atributos e métodos estáticos.
R.: Ok!

I4.5 O trabalho deve ser implementado com bom design de classes: baixo acoplamento, alta coesão (não ter replicação de código), com design baseado em responsabilidade e sem acoplamento implícito.
R.: Ok!

I4.6 O código deve estar legível, organizado e comentado.
R.: Ok!

I4.7 A implementação deve, necessariamente, utilizar o Greenfoot versão 3.9.0 (veja ANEXO A2).
R.: Ok!

I4.8 O código entregue deve estar compilando. Caso ocorram erros de compilação, o trabalho não será corrigido e a nota será zero.
R.: Ok!

I4.9 Não é permitido o uso de funções lambda e técnicas de programação funcional da linguagem Java (ex.:, operador ->, lista.forEach(...),  stream(), filter(), etc.).
R.: Ok!

I5.1 A implementação do jogo deve utilizar algum tipo de coleção (ArrayList, HashMap, etc.) Pode ser na implementação de algum ator ou mundo ou poderia ser para mostrar um histórico de pontuação, por exemplo. A coleção utilizada precisa ter utilidade real no jogo.
R.: Ok!

I5.2 A implementação deve usar herança: devem existir pelo menos três superclasses criadas por vocês (portanto, não contam as classes Actor e World), cujas subclasses tenham alguma implementação útil.
R.: Ok!


COMENTÁRIOS (OPCIONAIS)

Algum comentário sobre o tema do trabalho?
R: Foi muito bom fazer esse jogo! Estamos orgulhosos do resultado final, e pretendemos (não ironicamente) upar o jogo para fora do Greenfoot, estamos pensando em
criar um bando de dados de enigmas, pois vamos aprender no semestre que vem (eu espero). É um jogo muito flexível, podemos acrescentar várias fases e novas funcionalidades.
Preferimos deixar o jogo um pouco mais difícil que a maioria, mas acreditamos que ao seguir adequadamente as instruções (principalmente sobre as moedas), o jogo fica bem mais
tranquilo. Caso o Run if You Can seja escolhido para o UFLA de Portas Abertas, iremos, se permitido, implementar o sitema de vários enigmas e variações extras de posições dos itens
e etc. Resumindo, foi muito bom fazer esse projeto, é a alma da disciplina sem dúvidas, é muito importante para frisar os conceitos de POO, e pretendemos continuar movimentando o projeto.

Algum comentário sobre o Greenfoot?
R: Retiro tudo que eu disse de bom sobre ele na primeira entrega! Brincadeira :-), mas tivemos problemas com o Greenfoot, em um momento ele travou completamente e quase me levou junto, pensei
que tinha perdido todo progresso. Além disso, ele trava constantemente o PC todo. No entando, reconhecemos que ele é fundamental para o projeto e que ele ajuda MUITO, ele melhora a percepção de blocos e 
sem falar da facilidade em debugar com o 'reiniciar', o 'pausar' e o depurador.