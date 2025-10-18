package GladiatorData;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;

public class GladiatorCombatLog implements Closeable {
    private static BufferedWriter writer;

    static {
        try {
            writer = new BufferedWriter(new java.io.FileWriter("./src/GladiatorData/CombatLog", true));
        } catch (IOException e) {
            System.out.println("Failed to load the file.");
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws IOException {
        System.out.println("Writer closed");
        if (writer != null) {
            writer.close();
        }
    }

    public static void writer(String gladiator1, String gladiator2, String winner) throws IOException {
        writer.write(gladiator1 + " VS " + gladiator2 + " - winner is " + winner + "\n");
        writer.flush();
    }
}