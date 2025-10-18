package GladiatorData;
import GladiatorBL.Gladiators;

public class GladiatorBuilder {
    private String name;
    private int maxHealth = 10;
    private int attack = 1;

    public GladiatorBuilder(String name) {
        this.name = name;
    }

    public GladiatorBuilder maxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
        return this;
    }

    public GladiatorBuilder attack(int attack) {
        this.attack = attack;
        return this;
    }

    public Gladiators build() {
        return new Gladiators(this.name, this.maxHealth, this.attack);
    }
}