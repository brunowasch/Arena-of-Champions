import java.util.Random;

public class GenerateEnemy {
    public static Enemy generateEnemy() {
        String[] names = { 
            "Malakor, o Pálido", 
            "Valthazar Grey", 
            "Morgathos, o Devorador de Almas", 
            "Xardas, o Atemporal", 
            "Sanguinis, o Bispo de Sangue"
        };
        Random random = new Random();
        int health = 100 + random.nextInt(51);
        int attack = 20 + random.nextInt(11);
        int defense = 5 + random.nextInt(6);
        String name = names[random.nextInt(names.length)];

        return new Enemy(name, health, attack, defense);
    }
}
