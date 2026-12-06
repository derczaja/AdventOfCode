from pathlib import Path

input_path = Path(__file__).parent / "../../inputs/input_2.txt"
all_waypoints = ['r','o','y','g','b','v']

with open(input_path, "r") as file:
   input = file.read()

waypoints = {}

def waypointIsOpen(wayPointToCheck):
    if wayPointToCheck in waypoints:
        if waypoints[wayPointToCheck] > 0: return True
        else: return False
    else: return False
    

#calculate the occurance of each char in the input
for char in input:
    if char in waypoints:
        waypoints[char] += 1
    else:
        waypoints[char] = 1


input_length = sum(waypoints.values())
steps = 0
actualWaypointIndex = 0
desiredWaypointIndex = 0

#checking which steps next
for char in input: #vielleicht eins zu wenig?
        if waypointIsOpen(all_waypoints[actualWaypointIndex]):
                waypoints[all_waypoints[actualWaypointIndex]] -= 1
                steps += 6
        else:
            desiredWaypointIndex = (desiredWaypointIndex - 1) % 6
            for number in range(5,0,-1):
                if waypointIsOpen(all_waypoints[desiredWaypointIndex]):
                    steps += number
                    actualWaypointIndex = desiredWaypointIndex
                    waypoints[all_waypoints[actualWaypointIndex]] -= 1
                    break
                else:
                    desiredWaypointIndex = (desiredWaypointIndex - 1) % 6
            
print("Lösung:", steps, "Schritte") #6445