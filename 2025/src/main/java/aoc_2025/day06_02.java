import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public static void main(String[] args) throws IOException {

    String filePath = "/Users/derczaja/IdeaProjects/Projekte/AdventOfCode/src/main/resources/aoc_2025/input_6.txt";
    List<String[]> taskLisk = createTaskList(filePath);
    long result = createOperationsList(taskLisk, filePath);

    System.out.println("The result is: " + result); //10603075273949
}

static List<String[]> createTaskList(String filePath) throws IOException {
    List<String[]> tasks = new ArrayList<>();

    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = br.readLine()) != null) {
            int lineLength = line.length();
            String[] temp = new String[lineLength];
            for (int i = 0; i < line.length(); i++) {
                temp[i] = String.valueOf(line.charAt(i));
            }
            tasks.add(temp);
        }
    }
    return tasks;
}

static long createOperationsList(List<String[]> taskList, String filePath) throws IOException {
    long result = 0;
    boolean operationIsAdd = true; // true = add, false = multiply
    long charsPerLine = getLongestLineLength(filePath);
    boolean operatorIsSet = false;

    List<Long> operators = new ArrayList<>();

    for (int i = 0; i < charsPerLine + 1; i++) {
        if (!operatorIsSet) {
            operationIsAdd = operationIsAdd(taskList.get(4)[i]); // TODO
            operatorIsSet = true;
        }

        // check which operation for this block
        if (!(taskList.get(4).equals("")) && !(operatorIsSet)) { // TODO
            if (operationIsAdd(taskList.get(3)[i])) {
                operationIsAdd = true;
            } else {
                operationIsAdd = false;
            }
        }

        // build string for each number
        StringBuilder numberBuilder = new StringBuilder();
        if (i < taskList.get(0).length) numberBuilder.append(taskList.get(0)[i]);
        if (i < taskList.get(1).length) numberBuilder.append(taskList.get(1)[i]);
        if (i < taskList.get(2).length) numberBuilder.append(taskList.get(2)[i]);
        if (i < taskList.get(3).length) numberBuilder.append(taskList.get(3)[i]);  // TODO
        String numberString = numberBuilder.toString().trim();

        if (numberString.equals("")) {
            if (operationIsAdd) { // TODO
                long operationResult = calculateOperation(operators, true);
                result += operationResult;
            } else {
                long operationResult = calculateOperation(operators, false);
                result += operationResult;
            }
            operators.clear();
            operatorIsSet = false;
        } else {
            operators.add(Long.parseLong(numberString));
        }
    }

    return result;
}

static long calculateOperation(List<Long> operators, boolean operationIsAdd) {
    long result = 0;

    if (operationIsAdd) {
        for (Long operator : operators) {
            result += operator;
        }
    } else {
        result = 1;
        for (Long operator : operators) {
            result *= operator;
        }
    }
    return result;
}

static boolean operationIsAdd(String operation) {
    return operation.equals("+");
}

static long getLongestLineLength(String filePath) throws IOException {
    long maxLength = 0;
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = br.readLine()) != null) {
            if (line.length() > maxLength) {
                maxLength = line.length();
            }
        }
    }
    return maxLength;
}