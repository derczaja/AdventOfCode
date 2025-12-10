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

                    //now an ID is invalid if it is made only of some sequence of digits repeated at least twice
                    for (int len = 1; len <= currentIDString.length() / 2; len++) {
                        if (currentIDString.length() % len == 0) {
                            String pattern = currentIDString.substring(0, len);
                            StringBuilder builder = new StringBuilder();
                            int repeatCounter = currentIDString.length() / len;
                            for (int r = 0; r < repeatCounter; r++) {
                                builder.append(pattern);
                            }
                            if (builder.toString().equals(currentIDString)) {
                                sumOfInvalidIDs += j;
                                break;  // do not check if there is another invalid pattern match, in order to avoid double counting
                            }
                        }
                    }
                }
            }
        }
    }

    System.out.println("The result is: " + sumOfInvalidIDs);    //25912654282
}