import java.util.ArrayList;
import java.util.List;

public class Character {
    private String name;
    private int attackPower;
    private int defense;
    private List<String> inventory;

    public Character(String name, int health, int attack, int defense) {
        this.name = name;
        this.attackPower = attack;
        this.defense = defense;
        this.inventory = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public int getAttackPower() {
        return attackPower;
    }
    public int getDefense() {
        return defense;
    }
    public List<String> getInventory() {
        return inventory;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }
    public void setDefense(int defense) {
        this.defense = defense;
    }
    public void setInventory(List<String> inventory) {
        this.inventory = inventory;
    }

    public void attack(Character target) {
        int damage = this.attackPower - target.getDefense();
        if (damage > 0) {
            System.out.println(this.name + " Atacou " + target.getName() + ", causando " + damage + " de dano!");
        } else {
            System.out.println(this.name + " Atacou " + target.getName() + ", mas ele desviou!");
        }    
    }
    
    public void defend() {
        System.out.println(this.name + " se defendeu!");
    }

    public void takeDamage(int damage) {
        int actualDamage = damage - this.defense;
        if (actualDamage > 0) {
            System.out.println(this.name + " recebeu " + actualDamage + " de dano!");
        } else {
            System.out.println(this.name + " se defendeu completamente!");
        }
    }

    public void beAlive(boolean alive) {
        if (alive) {
            System.out.println(this.name + " está vivo!");
        } else {
            System.out.println(this.name + " morreu!");
        }
    }
}