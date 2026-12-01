import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public static void main(String[] args) throws IOException {

    String filePath = "/Users/derczaja/IdeaProjects/Projekte/AdventOfCode/src/main/resources/aoc_2025/input_4.txt";

    int removedRolls = 0;

    Map<String, Character> storage = new HashMap<>();
    int storageY = 0;
    int storageX = 0;

    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;

        //Create storage map
        while ((line = reader.readLine()) != null) {
            storageY++;
            if (storageX == 0) {
                storageX = line.length();
            }

            for (int col = 0; col < storageX; col++) {
                // only add a position if it contains a roll
                if (line.charAt(col) == '@') {
                    storage.put(cordAsString(col, storageY - 1), line.charAt(col));
                }
            }
        }

        markAccessibleRolls(storage, storageX, storageY);

        while (countAccessibleRolls(storage, storageX, storageY) > 0) {
            // remove all accessible rolls from storage
            removedRolls += removeAccesibleRolls(storage, storageX, storageY);
            // mark accessible rolls for next iteration
            markAccessibleRolls(storage, storageX, storageY);
        }
    }

    System.out.println("Number of removed rolls: " + removedRolls); //8765
}

static String cordAsString(int x, int y) {
    return x + "," + y;
}

static int getX(String coordinate) {
    return Integer.parseInt(coordinate.split(",")[0]);
}

static int getY(String coordinate) {
    return Integer.parseInt(coordinate.split(",")[1]);
}

static boolean isCorner(String coord, int storageX, int storageY) {
    //upper left corner
    if (getX(coord) == 0 && getY(coord) == 0) return true;
    //upper right corner
    if (getX(coord) == storageY && getY(coord) == 0) return true;
    //bottom left corner
    if (getX(coord) == 0 && getY(coord) == storageY - 1) return true;
    //bottom right corner
    if (getX(coord) == storageX - 1 && getY(coord) == storageY - 1) return true;
    return false;
}

// Check accessibility for rolls on upper edge (excluding corners)
static boolean checkAccessAtUpperEdge(Map<String, Character> storage, int x, int y) {
    int accessibleRolls = 0;
    if (checkEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouthEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouth(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouthWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkWest(storage, x, y)) {
        accessibleRolls++;
    }
    return accessibleRolls < 4;
}

// Check accessibility for rolls on bottom edge (excluding corners)
static boolean checkAccessAtBottomEdge(Map<String, Character> storage, int x, int y) {
    int accessibleRolls = 0;
    if (checkWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorthWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorth(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorthEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkEast(storage, x, y)) {
        accessibleRolls++;
    }
    return accessibleRolls < 4;
}

static boolean checkAccessAtLeftEdge(Map<String, Character> storage, int x, int y) {
    int accessibleRolls = 0;
    if (checkNorth(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorthEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouthEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouth(storage, x, y)) {
        accessibleRolls++;
    }
    return accessibleRolls < 4;
}

static boolean checkAccessAtRightEdge(Map<String, Character> storage, int x, int y) {
    int accessibleRolls = 0;
    if (checkSouth(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouthWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorthWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorth(storage, x, y)) {
        accessibleRolls++;
    }
    return accessibleRolls < 4;
}

static boolean checkAccessAtInnerPosition(Map<String, Character> storage, int x, int y) {
    int accessibleRolls = 0;
    if (checkNorth(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorthEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouthEast(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouth(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkSouthWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkWest(storage, x, y)) {
        accessibleRolls++;
    }
    if (checkNorthWest(storage, x, y)) {
        accessibleRolls++;
    }
    return accessibleRolls < 4;
}

// methods to check neighbors
static boolean checkNorth(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x, y - 1));
}

static boolean checkNorthEast(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x + 1, y - 1));
}

static boolean checkEast(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x + 1, y));
}

static boolean checkSouthEast(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x + 1, y + 1));
}

static boolean checkSouth(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x, y + 1));
}

static boolean checkSouthWest(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x - 1, y + 1));
}

static boolean checkWest(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x - 1, y));
}

static boolean checkNorthWest(Map<String, Character> storage, int x, int y) {
    return storage.containsKey(cordAsString(x - 1, y - 1));
}

static void markAccessibleRolls(Map<String, Character> storage, int storageX, int storageY) {
    //Iterate through storage items and mark accessible rolls
    for (int y = 0; y < storageY; y++) {
        for (int x = 0; x < storageX; x++) {
            // check if current position is not empty
            if (storage.containsKey(cordAsString(x, y))) {

                // check if current position is a corner, if so mark as accessible and continue with next x
                if (isCorner(cordAsString(x, y), storageX, storageY)) {
                    storage.put(cordAsString(x, y), 'x');
                    continue;
                }

                //check if current position is on upper edge
                else if (y == 0) {
                    // check all adjacent positions
                    if (checkAccessAtUpperEdge(storage, x, y)) {
                        storage.put(cordAsString(x, y), 'x');
                        continue;
                    }
                }

                //check if current position is on bottom edge
                else if (y == storageY - 1) {
                    if (checkAccessAtBottomEdge(storage, x, y)) {
                        storage.put(cordAsString(x, y), 'x');
                        continue;
                    }
                }

                //check if current position is on left edge
                else if (x == 0) {
                    if (checkAccessAtLeftEdge(storage, x, y)) {
                        storage.put(cordAsString(x, y), 'x');
                        continue;
                    }
                }

                //check if current position is on right edge
                else if (x == storageX - 1) {
                    if (checkAccessAtRightEdge(storage, x, y)) {
                        storage.put(cordAsString(x, y), 'x');
                        continue;
                    }
                } else {
                    //check all adjacent positions for inner positions
                    if (checkAccessAtInnerPosition(storage, x, y)) {
                        storage.put(cordAsString(x, y), 'x');
                    }
                }
            }
        }
    }
}

static int countAccessibleRolls(Map<String, Character> storage, int storageX, int storageY) {
    int accessibleRolls = 0;
    for (int y = 0; y < storageY; y++) {
        for (int x = 0; x < storageX; x++) {
            String currentCoord = cordAsString(x, y);
            if (storage.containsKey(currentCoord)) {
                if (storage.get(currentCoord) == 'x') {
                    accessibleRolls++;
                }
            }
        }
    }
    return accessibleRolls;
}

static int removeAccesibleRolls(Map<String, Character> storage, int storageX, int storageY) {
    int removedRolls = 0;
    for (int y = 0; y < storageY; y++) {
        for (int x = 0; x < storageX; x++) {
            String currentCoord = cordAsString(x, y);
            if (storage.containsKey(currentCoord)) {
                if (storage.get(currentCoord) == 'x') {
                    storage.remove(currentCoord);
                    removedRolls++;
                }
            }
        }
    }
    return removedRolls;
}