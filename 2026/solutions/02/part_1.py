from pathlib import Path

input_path = Path(__file__).parent / "../../inputs/input_2.txt"

waypoints = ['r','o','y','g','b','v']
input = ""

with open(input_path, "r") as file:
    input = file.read()

stepCounter = 0
arrayIndex = 0
 
for char in input:
    if (char == waypoints[arrayIndex]):
        stepCounter += 6
        continue
    while True:
        if (char == waypoints[arrayIndex]):
            break
        else:
            arrayIndex = (arrayIndex + 1) % 6
        stepCounter += 1
    
print('Lösung:', stepCounter, "Schritte")   #3960