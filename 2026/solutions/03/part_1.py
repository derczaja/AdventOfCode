from pathlib import Path
input_path = Path(__file__).parent / "../../inputs/input_3.txt"

with open(input_path, "r") as file:
    for line in file:   #count chars in first line
        side_length = (len(line)-1) #dont count \n
        break

with open(input_path, "r") as file:

    x = y = 0
    field = [[0] * side_length for _ in range(side_length)]   #create array that represents the input field

    for line in file:
        for char in line:
            if char == '\n': break
            field[y][x] = char
            x += 1
        y += 1
        x = 0

def validIndex(number):
    if number < side_length:
        return True
    else:
        return False

validSquares = 0;

def checkValidSquare(x,y,n):
     if not (validIndex(x+n) and validIndex(y+n)):
        return False
     down = field[y+n][x]
     right = field[y][x+n]
     diag = field[y+n][x+n]
     if down == '#' and right == '#' and diag == '#':
         return True



for y in range(0,side_length):
    for x in range(0, side_length):
        if field[y][x] != '#':
            continue
        else:
            for n in range(1,side_length):
                if checkValidSquare(x,y,n) == True:
                    validSquares += 1

print("Squares:", validSquares) #415