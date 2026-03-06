import java.util.Scanner;

public class Main {
    public static void startGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("== Arena dos Campeões ==");
        System.out.print("Boas vindas à Arena dos Campeões!\n"
            + "Para começar, me diga quem você é:\n"
            + "1. Guerreiro\n"
            + "2. Mago\n"
            + "3. Arqueiro\n"
        );
        int choice = scanner.nextInt();
        Warrior warrior = null;
        Wizard wizard = null;
        Archer archer = null;

        do {
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Olá, Guerreiro!\nDigite seu nome: ");
                        String name = scanner.next();
                        name = name + ", o Guerreiro";
                        warrior = new Warrior(name);
                        System.out.println(warrior.getName() + ", prepare-se para a batalha!");
                        break;
                    case 2:
                        System.out.print("Olá, Mago!\nDigite seu nome: ");
                        name = scanner.next();
                        name = name + ", o Mago";
                        wizard = new Wizard(name);
                        System.out.println(wizard.getName() + ", prepare-se para a batalha!");
                        break;
                    case 3:
                        System.out.print("Olá, Arqueiro!\nDigite seu nome: ");
                        name = scanner.next();
                        name = name + ", o Arqueiro";
                        archer = new Archer(name);
                        System.out.println(archer.getName() + ", prepare-se para a batalha!");
                        break;
                    default:
                        System.out.println("Escolha inválida. Criando um Guerreiro por padrão.");
                        warrior = new Warrior("Guerreiro Padrão");
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida. Por favor, insira um número.");
                choice = 0;
            }
        } while(choice < 1 || choice > 3);
        scanner.close();
    }
    public static void main(String[] args) {
        startGame();
    }
}
