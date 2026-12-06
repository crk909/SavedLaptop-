f = open("temp.txt", "r")
f2 = open("ACNHKeepers.txt", "a")
x = f.readlines()
for line in x:
    print(line)
    user_in = input()
    if user_in != "k":
        continue
    else:
        f2.write(line)

f.close()
f2.close()