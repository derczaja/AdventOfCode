import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public static void main(String[] args) throws IOException {

    String filePath = "/Users/derczaja/IdeaProjects/Projekte/AdventOfCode/src/main/resources/aoc_2025/input_6.txt";
    int allPartsListY = checkNumOfOperands(filePath);
    String[][] allTasks = readTasks(filePath, allPartsListY);
    long result = executeTasks(allTasks, allPartsListY);

    System.out.println("The result is: " + result); //6757749566978
}

static String[][] readTasks(String filePath, int allPartsListY) throws IOException {
    String[][] allPartsList = null;

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        int lineCounter = 1;

        while ((line = reader.readLine()) != null) {
            List<String> currentPartsList = Arrays.asList(line.trim().split("\\s+"));
            for (int i = 0; i < currentPartsList.size(); i++) {
                if (lineCounter == 1) {
                    if (allPartsList == null) {
                        allPartsList = new String[currentPartsList.size()][allPartsListY];
                    }
                    allPartsList[i][lineCounter - 1] = currentPartsList.get(i);
                    continue;
                } else if (lineCounter == allPartsListY) {
                    //reading * or +
                    allPartsList[i][lineCounter - 1] = currentPartsList.get(i);
                    continue;
                }
                //reading numbers that are not in the first or last line
                else {
                    allPartsList[i][lineCounter - 1] = currentPartsList.get(i);
                }
            }
            lineCounter++;
        }
    }
    return allPartsList;
}

static long executeTasks(String[][] tasks, int maxTasksIndex) {
    long result = 0;
    for (String[] task : tasks) {
        if (task[maxTasksIndex - 1].equals("*")) {
            result += Long.parseLong(task[0]) * Long.parseLong(task[1]) * Long.parseLong(task[2]) * Long.parseLong(task[3]);
        }
        if (task[maxTasksIndex - 1].equals("+")) {
            result += Long.parseLong(task[0]) + Long.parseLong(task[1]) + Long.parseLong(task[2]) + Long.parseLong(task[3]);
        }
    }
    return result;
}

static int checkNumOfOperands(String filePath) throws IOException {
    int numOfOperands = 0;
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        while (reader.readLine() != null) {
            numOfOperands++;
        }
    }
    return numOfOperands;
}