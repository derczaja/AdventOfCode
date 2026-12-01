import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public static void main(String[] args) throws IOException {
    int splitCounter = 0;

    String filePath = "C:/Users/q673974/IdeaProjects/AdventOfCode/src/main/resources/aoc_2025/input_7.txt";
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        char[] previousLine = reader.readLine().toCharArray();
        // System.out.println(previousLine);
        char[] currentLine = new char[previousLine.length];
        // process each line
        while ((line = reader.readLine()) != null) {
                currentLine = line.toCharArray();

                splitCounter += createNewLine(previousLine, currentLine);
                previousLine = currentLine;
        }
    }
    System.out.println("Total splits: " + splitCounter);    //1678
}

static int createNewLine(char[] previousLine, char[] currentLine) {
    int splitCounter = 0;

    for (int i = 0; i < previousLine.length; i++) {
        // declare split flag to avoid double counting of splits
        boolean split = false;

        // Check if current position is a split point
        if (currentLine[i] == '^') {
            // if the current splitter does not need to split, mark it as 'x'
            if (previousLine[i] != '|') {
                currentLine[i] = 'x';
                continue;
            }
            // otherwise, split left ...
            if(currentLine[i-1] != '|' || currentLine[i-1] != '^') {
                currentLine[i-1] = '|';
                if (!(split)) splitCounter++;
                split = true;
            }
            // ... and split right
            if(currentLine[i+1] != '|' || currentLine[i+1] != '^') {
                currentLine[i+1] = '|';
                if (!(split)) splitCounter++;
                split = true;
            }
            continue;
        }
        // extend existing beams from previous line
        if(previousLine[i] == '|' || previousLine[i] == 'S') {
            currentLine[i] = '|';
        }
    }

    //System.out.println(currentLine);
    return splitCounter;
}