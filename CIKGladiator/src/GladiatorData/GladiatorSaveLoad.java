package GladiatorData;

import GladiatorBL.Gladiators;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class GladiatorSaveLoad {

    public static void readFile() {
        File myObj = new File("src/GladiatorData/SaveFile");

        try (Scanner myReader = new Scanner(myObj)) {
            for (int gladiatorIndex = 0; myReader.hasNextLine() ; gladiatorIndex++) {
                String data = myReader.nextLine();
                System.out.println(gladiatorIndex + ") " + data);
                gladiatorIndex++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void addGladiator(String name, int health, int attack) {
        try {
            FileWriter myWriter = new FileWriter("src/GladiatorData/SaveFile", true);
            myWriter.write(name + "," + health + "," + attack + "\n");
            myWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void removeGladiator(int gIndex) {
        ArrayList<Gladiators> gladiators = loadGladiators();

        if (gIndex < 0 || gIndex >= gladiators.size()) {
            System.out.println("Invalid gladiator number!");
            return;
        }

        try {
            FileWriter myWriter = new FileWriter("src/GladiatorData/SaveFile");
            for (int i = 0; i < gladiators.size(); i++) {
                if (i != gIndex) {
                    Gladiators g = gladiators.get(i);
                    myWriter.write(g.getName() + "," + g.getHealth() + "," + g.getAttack() + "\n");
                }
            }
            myWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static ArrayList<Gladiators> loadGladiators() {
        ArrayList<Gladiators> gladiators = new ArrayList<>();
        File myObj = new File("src/GladiatorData/SaveFile");

        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                String[] parts = data.split(",");

                String name = parts[0];
                int health = Integer.parseInt(parts[1]);
                int attack = Integer.parseInt(parts[2]);

                GladiatorBuilder builder = new GladiatorBuilder(name);

                if (health > 0) {
                    builder.maxHealth(health);
                }

                if (attack > 0) {
                    builder.attack(attack);
                }

                gladiators.add(builder.build());
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred while loading gladiators.");
            e.printStackTrace();
        }
        return gladiators;
    }
}