import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) throws IOException {

    int zeroCount = 0;
    int lockerState = 50;
    String filePath = "C:/Users/q673974/IdeaProjects/AdventOfCode/src/main/resources/aoc_2025/input_1.txt";

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {

            String currentRotationString = line.substring(1);
            int currentRotation = Integer.parseInt(currentRotationString);

            if (line.charAt(0) == 'L') {
                for (int i = 0; i < currentRotation; i++) {
                    lockerState = (lockerState - 1) % 100;
                    if (lockerState == 0) zeroCount++;
                }
            } else {
                for (int i = 0; i < currentRotation; i++) {
                    lockerState = (lockerState + 1) % 100;
                    if (lockerState == 0) zeroCount++;
                }
            }


        }
    }
    System.out.println("The answer is: " + zeroCount);  //6671
}