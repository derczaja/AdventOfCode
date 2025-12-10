import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public static void main(String[] args) throws IOException {

    String filePath = "/Users/derczaja/IdeaProjects/Projekte/AdventOfCode/src/main/resources/aoc_2025/input_5.txt";
    int freshIngredientsCount = 0;
    Map<Long, List<Long>> freshRanges = new HashMap<>();

    saveRanges(freshRanges, filePath);
    freshIngredientsCount = iterateIDs(freshRanges, filePath);

    System.out.println("Number of fresh ingredients: " + freshIngredientsCount);    //617
}

static void saveRanges(Map<Long, List<Long>> freshRanges, String filePath) throws IOException {
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            // check if all ranges have been read
            if (line.isBlank()) break;
            String[] currentRange = line.split("-");
            long lowerBound = Long.parseLong(currentRange[0]);
            long upperBound = Long.parseLong(currentRange[1]);
            freshRanges.computeIfAbsent(lowerBound, k -> new ArrayList<>()).add(upperBound);
        }

    }
}

static int iterateIDs(Map<Long, List<Long>> freshRanges, String filePath) throws IOException {
    boolean readingIDs = false;
    int freshCounter = 0;

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.isBlank()) readingIDs = true;
            if (!(line.isBlank()) && readingIDs) {
                long idToCheck = Long.parseLong(line);
                if (isFresh(freshRanges, idToCheck)) freshCounter++;
            }
        }
    }
    return freshCounter;
}

static boolean isFresh(Map<Long, List<Long>> freshRanges, long idToCheck) {
    // filter for all the Ranges that have a valid bottom range
    Map<Long, List<Long>> validRanges = freshRanges.keySet().stream().filter(k -> k <= idToCheck).collect(Collectors.toMap(k -> k, k -> freshRanges.get(k)));

    for (Map.Entry<Long, List<Long>> e : validRanges.entrySet()) {
        List<Long> upperBounds = e.getValue();
        for (Long upperBound : upperBounds) {
            if (idToCheck <= upperBound) return true;
        }
    }
    return false;
}
