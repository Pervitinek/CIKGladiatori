package GladiatorBL;

import GladiatorData.GladiatorBuilder;
import GladiatorData.GladiatorCombatLog;
import GladiatorData.GladiatorSaveLoad;

import java.io.IOException;
import java.util.ArrayList;

public class GladiatorArena {
    private final ArrayList<Gladiators> gladiators;

    public GladiatorArena(ArrayList<Gladiators> gladiators) {
        this.gladiators = gladiators;
    }

    public void fight(Gladiators g1, Gladiators g2) throws InterruptedException, IOException {
        int g1Health = g1.getHealth();
        int g2Health = g2.getHealth();

        System.out.println(g1.getName() + " (" + g1Health + " HP)" + " vs " +
                g2.getName() + " (" + g2Health + " HP)");

        while (g1Health > 0 && g2Health > 0) {
            if (g1Health > 0) {
                g1Health -= g2.getAttack();
                System.out.println(g2.getName() + " (" + g2Health + " HP)" + " attacked " + g1.getName() + " (" + g1Health + " HP)");
                Thread.sleep(1000);
            }
            if (g2Health > 0) {
                g2Health -= g1.getAttack();
                System.out.println(g1.getName() + " (" + g1Health + " HP)" + " attacked " + g2.getName() + " (" + g2Health + " HP)");
                Thread.sleep(1000);
            }
        }

        if (g1Health > 0) {
            System.out.println(g1.getName() + " has won the fight!");
            GladiatorCombatLog.writer(g1.getName(), g2.getName(), g1.getName());
        } else {
            System.out.println(g2.getName() + " has won the fight!");
            GladiatorCombatLog.writer(g1.getName(), g2.getName(), g2.getName());
        }
    }

    public void printGladiators() {
        for (int i = 0; i < gladiators.size(); i++) {
            Gladiators g = gladiators.get(i);
            System.out.println((i + 1) + ") " + g.getName() + " - HP: " + g.getHealth() + ", ATTACK: " + g.getAttack());
        }
    }

    public void addGladiator(String name, int health, int attack) {
        GladiatorBuilder builder = new GladiatorBuilder(name);
        if (health != 0) {
            builder.maxHealth(health);
        } else {
            builder.maxHealth(10);
        }

        if (attack != 0) {
            builder.attack(attack);
        } else {
            builder.attack(1);
        }

        Gladiators g = builder.build();
        gladiators.add(g);
        GladiatorSaveLoad.addGladiator(name, health, attack);
    }

    public void removeGladiator(int gIndex) {
        if (gIndex < 0 || gIndex >= gladiators.size()) {
            System.out.println("Invalid gladiator number!");
            return;
        }
        gladiators.remove(gIndex);
        GladiatorSaveLoad.removeGladiator(gIndex);
    }
}
