import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) throws IOException {

    String filePath = "C:/Users/q673974/IdeaProjects/AdventOfCode/src/main/resources/aoc_2025/input_3.txt";
    long totalJoltage = 0;

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;

        while ((line = reader.readLine()) != null) {
            int[] finalNumbers = new int[12];
            int lastUsedIndex = -1;
            int lineLength = line.length();

            for (int i = 12; i > 0; i--) {
                int currentBiggestNumber = 0;
                int indexLimit = line.length() - i;
                for (int j = 0; j <= indexLimit; j++) {
                    if (j != 100) {
                        int currentChar = Integer.parseInt("" + line.charAt(j));
                        if (currentChar > currentBiggestNumber && j > lastUsedIndex) {
                            currentBiggestNumber = currentChar;
                            lastUsedIndex = j;
                        }
                    }
                }
                finalNumbers[12 - i] = currentBiggestNumber;
            }

            StringBuilder sb = new StringBuilder();
            for (int number : finalNumbers) {
                sb.append(number);
            }
            totalJoltage += Long.parseLong(sb.toString());
        }
    }

    System.out.println("The answer is: " + totalJoltage);   // 169685670469164
}