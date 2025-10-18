import GladiatorBL.GladiatorArena;
import GladiatorBL.Gladiators;
import GladiatorData.GladiatorSaveLoad;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException, IOException {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Gladiators> gladiators = GladiatorSaveLoad.loadGladiators();
        GladiatorArena arena = new GladiatorArena(gladiators);

        while (true) {
            System.out.println("\n1. View all gladiators");
            System.out.println("2. Add a new gladiator");
            System.out.println("3. Remove a gladiator");
            System.out.println("4. Start a fight");
            System.out.println("5. Exit");
            System.out.println("----------------------------");

            int userInput = scanner.nextInt();
            scanner.nextLine();

            switch (userInput) {
                case 1:
                    arena.printGladiators();
                    break;
                case 2:
                    System.out.print("Enter the gladiator's name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter their health: ");
                    int health = scanner.nextInt();
                    System.out.print("Enter their attack: ");
                    int attack = scanner.nextInt();
                    scanner.nextLine();
                    arena.addGladiator(name, health, attack);
                    break;
                case 3:
                    System.out.print("Enter the gladiator's number: ");
                    int gIndex = scanner.nextInt() - 1;
                    arena.removeGladiator(gIndex);
                    break;
                case 4:
                    if (gladiators.size() < 2) {
                        System.out.println("You need at least 2 gladiators to fight!");
                        break;
                    }
                    System.out.print("Choose the first gladiator (number): ");
                    int g1Index = scanner.nextInt() - 1;
                    System.out.print("Choose the second gladiator (number): ");
                    int g2Index = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (g1Index >= 0 && g1Index < gladiators.size() && g2Index >= 0 && g2Index < gladiators.size() && g1Index != g2Index) {
                        arena.fight(gladiators.get(g1Index), gladiators.get(g2Index));
                    } else {
                        System.out.println("Invalid gladiator selection!");
                    }
                    break;
                case 5:
                    System.out.println("Ending the program.");
                    return;
                default:
                    System.out.println("Choose a number from 1 to 5.");
            }
        }
    }
}