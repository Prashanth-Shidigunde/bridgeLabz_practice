package day17;

import java.io.*;
import java.util.*;

public class BinarySearchFile {

    // Read words from file
    public static ArrayList<String> readWords(String fileName) {

        ArrayList<String> words = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(fileName));

            String line;

            while ((line = br.readLine()) != null) {

                line = line.toLowerCase()
                           .replaceAll("[^a-zA-Z ]", "");

                String[] temp =
                        line.split("\\s+");

                for (String word : temp) {

                    if (!word.isEmpty()) {
                        words.add(word);
                    }
                }
            }

            br.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return words;
    }

    public static int binarySearch(ArrayList<String> words,String target) {

        int left = 0;
        int right = words.size() - 1;

        while (left <= right) {

            int mid =
                    left + (right - left) / 2;

            int result =
                    words.get(mid)
                         .compareTo(target);

            if (result == 0) {
                return mid;
            }

            if (result < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        ArrayList<String> words =
                readWords("text1.txt");

        Collections.sort(words);

        String target = "java";

        int index =
                binarySearch(words, target);

        if (index != -1) {

            System.out.println(
                    "Found at index : "
                            + index);

        } else {

            System.out.println(
                    "Word not found");
        }
    }
}