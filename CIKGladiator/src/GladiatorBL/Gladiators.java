package GladiatorBL;

public class Gladiators {
    private final String name;
    private final int maxHealth;
    private final int attack;

    public Gladiators(String name, int maxHealth, int attack) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.attack = attack;
    }

    public String getName() {
        return name;
    }
    public int getHealth() {
        return maxHealth;
    }
    public int getAttack() {
        return attack;
    }
}