from collections import Counter
from pathlib import Path

input_path = Path(__file__).parent / "../../inputs/input_1.txt"

with open(input_path, "r", encoding="utf-8") as file:
    counts = {}
    top = []
    for line in file:
        value = int(line.strip())
        if value in counts:
            counts[value] += 1
        else:
            counts[value] = 1

top = Counter(counts).most_common()[:-4:-1]

result = top[0][0] * top[1][0] * top[2][0]

print("Die häufigsten Zahlen sind:", top[0][0], top[1][0], top[2][0])
print("Lösung:", result)    #136550880