<h1 align="center">
LDTS_L12G05:
</h1>

- O nosso projeto será a implementação de uma variação do jogo “Snake”.
- Nele, a cobra terá a mobilidade usual do jogo, onde conseguirá se movimentar pelo mapa.
- O objetivo final do jogo é passar os 3 níveis (chegar aos 35 pontos).
- O jogo contará com várias features, como velocidade de movimentação, mudança de tamanho, moedas de diferentes efeitos e níveis de dificuldade.
- Este projeto foi desenvolvido por Ana Carvalhal (up202305274@fe.up.pt), Bogos Sismanoglu (up202201389@fe.up.pt) e Luísa Claro (up202303917@fe.up.pt), no âmbito do projeto de LDTS 24/25.

## FEATURES

- **Menu inicial:** Uma tela inicial com a apresentação do jogo, onde será possível selecionar:
    - Jogar: Começa o jogo
    - Info: Mostra a informação sobre o jogo, como efeito das moedas e pontos de cada nível
    - Sair: Fecha o jogo

- **Nível:** Três tipos de níveis serão implementados (fácil, médio, difícil).  A velocidade e a quantidade de moedas serão atribuídos de acordo com a dificuldade do nível. No começo de cada nível:
    - Fácil: 2 moedas vermelhas e 8 moedas de qualquer outra cor e velocidade de jogo = 250 milissegundos
    - Médio: Acrescentadas 5 moedas vermelhas e 10 de qualquer outra cor e velocidade de jogo = 150 milissegundos
    - Dífícil: Acrescentadas 10 moedas vermelhas e 5 de qualquer outra cor e velocidade de jogo = 100 milissegundos

- **Movimentação:** A cobra terá uma mobilidade básica: cima, baixo, esquerda e direita. Será controlada pelo utilizador através das setas do teclado.

- **Moedas:** No decorrer do jogo aparecerão moedas espalhadas aleatoriamente pelo mapa. Serão implementadas moedas de diferentes cores e funcionalidades:
    - Amarela (padrão): A cobra acumula um ponto e aumenta um “segmento”
    - Laranja: A cobra acumula um ponto e aumenta dois “segmentos”
    - Verde: A cobra diminui um “segmento”
    - Roxa: A cobra acelera
    - Azul: A cobra desacelera
    - Vermelha: A cobra “morre” e o jogo encerra
      As moedas vermelhas só serão criadas no começo do nível, de modo a não provocar uma contaminação no mapa, já que as outras moedas surgem de forma aleatória.
      Além disso, se a cobra coletar uma moeda verde quando só tem um segmento, ela “morre” e o jogo acaba.

- **Pontuação:** O jogo termina quando o jogador atinge uma certa pontuação: fácil = 10p, médio = 25p e difícil = 35p.

- **Velocidade:** O jogo começará com uma velocidade padrão e aumentará conforme o nível ou conforme as moedas de controlo de velocidade (azul e roxa).

- **Mudança de tamanho:**  Como explicado anteriormente, se a cobra capturar certas moedas (amarela/padrão, laranja, e verde) o seu tamanho é modificado.

- **Som:**  No menu, toca uma música e durante o jogo, quando uma moeda é coletada ou quando a cobra morre toca um som.


## DESIGN
Tela inicial
<p align="center">
<img src="https://github.com/user-attachments/assets/d0e45210-84c7-42b8-906d-b33ac8b11574">
</p>

Tela de informação do jogo
<p align="center">
<img src="https://github.com/user-attachments/assets/4949f461-1727-4a61-80b8-456a5007bb69">
</p>

Telas de mensagem
<p align="center">
<img src="https://github.com/user-attachments/assets/453ea8a5-e9a3-40e5-8440-ff86ac82ebb2">
</p>

Nível fácil, médio, dificil
<p align="center">
<img src="https://github.com/user-attachments/assets/2b0722e5-de78-47f7-94ea-b4f7c244e4f8">
</p>

Atalho para vídeo curto para mostrar funcionamento do jogo
<p align="center">
<img src="https://github.com/user-attachments/assets/057c2aab-6331-4335-bd22-73ad7ee4f947">
</p>

## UML
<p align="center">
<img src ="https://github.com/user-attachments/assets/88b6ee04-a220-44dd-8297-faa9dcefe276"> 
</p>


## DESIGN PATERNS

**State**
- Serve para gerir os estados do jogo (Menu e Game).
- Está de acordo com:
    - Single Responsibility Principle (SRP): Cada estado tem a responsabilidade única de controlar o comportamento do jogo, apesar de reconhecermos que o GameState esteja a violar o SRP
    - Open-Closed Principle (OCP): Novos estados podem ser adicionados sem modificar os estados existentes
    - Liskov Substitution Principle (LSP): O funcionamento é correto ao substituir instâncias de um estado por outro

**MVC (Model-View-Controller)**
- Serve para estruturar a separação entre lógica (modelo), visualização e controlo do jogo.
- Model:
    - GameState: mantém o estado do jogo
    - MenuState: mantém o estado do menu
- View:
    - GameViewer: renderiza o estado do jogo
    - MenuViewer: renderiza o menu
    - SnakeViewer: renderiza a cobra
    - CoinViewer: renderiza as moedas
    - Message Viewer: renderiza a mensagem
    - ScoreViewer: renderiza a pontuação
- Controller:
    - GameController: gerencia inputs do jogo
    - MenuController: gerencia inputs do menu


**Strategy**
- Serve para implementar, por exemplo, os diferentes níveis através de Difficulty.
- Está de acordo com:
    - Single Responsibility Principle (SRP): A classe Difficulty tem uma responsabilidade única.
    - Open-Closed Principle (OCP): É possível adicionar níveis sem alterar a Classe Difficulty


**Game Loop**
- Serve para atualizar continuamente o estado do jogo


## CODE SMELLS
- **Violação do SRP:** A classe GameState viola o SRP, já que tem responsabilidades diferentes (gerenciar cobra, moedas, pontuação e níveis)
- **Acoplamento Alto:** Classes como Snake, Game, e GameState são muito interdependentes
- **Dependências:** Muitas dependências diretas entre classes ao invés de interfaces
- **Acesso de métodos:** Algumas classes acessam muitos métodos de outras classes


- Seriam necessárias melhorias como:
    - Dividir GameState em classes menores com responsabilidades específicas
    - Reduzir acoplamento entre classes
    - Usar injeção de dependência ao invés de acoplamento direto
    - Depender de abstrações em vez de implementações concretas

**Coverage**



## TESTING
**Coverage report:**

<img src="https://github.com/user-attachments/assets/79623ef8-bcbd-4a10-9c80-718e9b93ce4d">


**Mutation testing report:**

 <img src="https://github.com/user-attachments/assets/62fc3ffd-426a-423c-b6ee-aad7ce10dffb">

https://indigo-mirabel-81.tiiny.site/

## AUTOAVALIAÇÃO
- Acreditamos que o grupo trabalhou equilibradamente.
    - A Ana focou-se principamente no desenvolvimento da lógica do jogo em geral e na implementação dos testes.
    - O Bogos focou-se principalmente na implementação dos testes, do sistema de áudio, e do menu do jogo.
    - A Luísa focou-se principalmente no desenvolvimento da lógica do jogo em geral, e na elaboração dos diagramas UML e na redação do read me do projeto.
- Deste modo:
    - Ana: 33,3%
    - Bogos: 33,3%
    - Luísa: 33,3%
