import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public static void main(String[] args) throws IOException {

    String filePath = "/Users/derczaja/IdeaProjects/Projekte/AdventOfCode/src/main/resources/aoc_2025/input_5.txt";
    long freshIDsCount = countFreshIDs(filePath);
    System.out.println("Number of ingredients considered as fresh: " + freshIDsCount);  //338258295736104
}

static long countFreshIDs(String filePath) throws IOException {
    List<Long[]> freshRanges = new ArrayList<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.isBlank()) break;
            String[] currentRange = line.split("-");
            long lowerBound = Long.parseLong(currentRange[0]);
            long upperBound = Long.parseLong(currentRange[1]);
            freshRanges.add(new Long[]{lowerBound, upperBound});
        }

        if (freshRanges.isEmpty()) return 0;

        freshRanges.sort(Comparator.comparing(a -> a[0]));

        long totalFreshIDs = 0;
        long currentLowerBound = freshRanges.get(0)[0];
        long currentUpperBound = freshRanges.get(0)[1];

        for (int i = 1; i < freshRanges.size(); i++) {
            long nextLow = freshRanges.get(i)[0];
            long nextUp = freshRanges.get(i)[1];

            if (nextLow <= currentUpperBound + 1) {
                if (nextUp > currentUpperBound) currentUpperBound = nextUp;
            } else {
                totalFreshIDs += (currentUpperBound - currentLowerBound + 1);
                currentLowerBound = nextLow;
                currentUpperBound = nextUp;

            }
        }
        totalFreshIDs += (currentUpperBound - currentLowerBound + 1);

        return totalFreshIDs;
    }
}
