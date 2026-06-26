package day17;
import java.io.BufferedReader;
import java.io.FileReader;

public class LinearSearchFile {

    // Read all words from file and store in array
    public static int readWords(String fileName, String[] words) {

        int count = 0;

        try {
            BufferedReader br =
                    new BufferedReader(
                            new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {

                // Convert to lowercase and remove punctuation
                line = line.toLowerCase()
                           .replaceAll("[^a-zA-Z ]", "");

                String[] tempWords = line.split("\\s+");

                for (String word : tempWords) {

                    if (!word.isEmpty()) {
                        words[count++] = word;
                    }
                }
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return count;
    }

    // Linear search and count occurrences
    public static int searchWord(String[] words,
                                 int size,
                                 String target) {

        int frequency = 0;

        for (int i = 0; i < size; i++) {

            if (words[i].equals(target)) {

                System.out.println(
                        "Found at index : " + i);

                frequency++;
            }
        }

        return frequency;
    }

    // Display all stored words (optional)
    public static void displayWords(String[] words,
                                    int size) {

        for (int i = 0; i < size; i++) {
            System.out.print(words[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        String[] words = new String[10000];

        String target = "prashanth";

        // Read file and get total words count
        int size = readWords("text1.txt", words);

        System.out.println("Total Words = " + size);

        // Optional: Display all words
        displayWords(words, size);

        // Search target word
        int frequency =
                searchWord(words, size, target);

        System.out.println(
                "\nTotal occurrences of \"" +
                target + "\" = " + frequency);
    }
}