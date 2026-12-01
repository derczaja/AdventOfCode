import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) throws IOException {

    String filePath = "C:/Users/q673974/IdeaProjects/AdventOfCode/src/main/resources/aoc_2025/input_3.txt";
    long totalJoltage = 0;

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;

        while ((line = reader.readLine()) != null) {
            int currentBiggest = 0;

            for (int i = 0; i < line.length(); i++) {
                for (int j = i + 1; j < line.length(); j++) {
                    char currentCharOne = line.charAt(i);
                    char currentCharTwo = line.charAt(j);
                    String currentString = "" + currentCharOne + currentCharTwo;
                    int currentValue = Integer.parseInt(currentString);

                    if (currentValue > currentBiggest) {
                        currentBiggest = currentValue;
                    }
                }
            }
            totalJoltage += currentBiggest;
        }
    }

    System.out.println("The answer is: " + totalJoltage);   //17155
}