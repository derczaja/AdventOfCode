import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) throws IOException {
    long sumOfInvalidIDs = 0;


    String filePath = "C:/Users/q673974/IdeaProjects/AdventOfCode/src/main/resources/aoc_2025/input_2.txt";

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

            for (int i = 0; i < parts.length; i++) {
                String currentRange = parts[i];
                String[] rangeParts = currentRange.split("-");

                long lowerRangeInt = Long.parseLong(rangeParts[0]);
                long upperRangeInt = Long.parseLong(rangeParts[1]);

                for (long j = lowerRangeInt; j <= upperRangeInt; j++) {
                    //actual invalid testing
                    String currentIDString = String.valueOf(j);
                    if (currentIDString.length() % 2 == 0) {
                        int mid = currentIDString.length() / 2;
                        String[] split = new String[]{currentIDString.substring(0, mid), currentIDString.substring(mid)};
                        if (split[0].equals(split[1])) {
                            sumOfInvalidIDs += j;
                        }
                    }
                }
            }
        }
    }

    System.out.println("The result is: " + sumOfInvalidIDs);    //19574776074
}