# Arena dos Campeões - Batalha em Turnos

Este projeto é o desafio final do módulo de **Java e Orientação a Objetos** da **Teach 3035**.  
Trata-se de um mini jogo de RPG jogável via terminal, onde o jogador assume o papel de um herói para enfrentar inimigos em combates estratégicos.

---

## Estrutura do Projeto (Scaffolding)

O código está organizado seguindo os princípios de **Programação Orientada a Objetos**, com a seguinte estrutura de arquivos:

- `Character.java`: Classe base que contém atributos como nome, vida, ataque e defesa.  
- `Warrior.java`: Subclasse específica para a classe **Guerreiro**.  
- `Wizard.java`: Subclasse específica para a classe **Mago**.  
- `Archer.java`: Subclasse específica para a classe **Arqueiro**.  
- `Enemy.java`: Classe para representar os oponentes na arena.  
- `GenerateEnemy.java`: Classe utilitária para gerar inimigos com nomes e atributos variados.  
- `Main.java`: Ponto de entrada do sistema que gerencia o fluxo principal e o menu.

---

## Sobre o Jogo

Na **Arena dos Campeões**, você deve escolher uma classe de personagem e sobreviver a batalhas por turnos contra inimigos aleatórios.

O objetivo principal é **derrotar os oponentes sem que a vida do seu herói chegue a zero**.

### Regras Principais

- **Criação**: O jogador define um nome e escolhe entre as classes: **Guerreiro**, **Mago** ou **Arqueiro**.
- **Combate**: A cada turno, é possível escolher entre:
  - Atacar
  - Defender
  - Usar poção
- **Poção**: O jogador pode usar **Poções de Cura**, que recuperam **20 pontos de vida** (limitado a **3 por partida**).
- **Condição de Vitória**: A partida termina quando **os inimigos forem derrotados**.

---

## Como Rodar

Para compilar e executar o jogo, abra o terminal e utilize os seguintes comandos:

```bash
# Entre na pasta do projeto
cd Arena-of-Champions

# Compile o arquivo principal (e suas dependências)
javac Main.java

# Inicie o jogo
java Main
```
## Tecnologias utilizadas
<p>
  <img alt="Java" title="Java" width="30px" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/java/java-original.svg"/>
  <img alt="VSCode" title="VSCode" width="30px" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/vscode/vscode-original.svg"/>
</p>

## Autor
<table>
  <tr>
    <td align="center">
      <a href="https://github.com/brunowasch">
        <img src="https://avatars.githubusercontent.com/brunowasch" width="100px;" alt="Bruno Waschburger Silva"/><br />
        <sub><b>Bruno Waschburger Silva</b></sub>
      </a>
      <br />
      📧 bwaschburger@gmail.com
    </td>
  </tr>
</table>
