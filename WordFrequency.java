
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Scanner;

public class WordFrequency {
    public static void main(String[] args) {

        try {
            File file = new File("input.txt");
            Scanner sc = new Scanner(file);

            HashMap<String, Integer> frequency = new HashMap<>();

            while (sc.hasNext()) {
                String word = sc.next().toLowerCase();
                word = word.replaceAll("[^a-zA-Z]", "");

                if (!word.isEmpty()) {
                    frequency.put(word,
                        frequency.getOrDefault(word, 0) + 1);
                }
            }

            sc.close();

            FileWriter writer = new FileWriter("output.txt");

            for (String word : frequency.keySet()) {
                writer.write(word + " : " + frequency.get(word) + "\n");
            }

            writer.close();

            System.out.println("Word frequency counted successfully!");
            System.out.println("Result saved in output.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
