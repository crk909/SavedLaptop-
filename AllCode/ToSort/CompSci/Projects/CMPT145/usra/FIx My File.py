j = open("AnimalCrossingPostTimesApril-2.txt", "r")

g = open("AnimalCrossingTimesApril-2fixed.txt", "w")
x = j.readlines()
for line in x:
    cool = [int(x) for x in line.split()]
    if cool[0] > 11:
        cool[0] = cool[0] - 12
    else:
        cool[0] = cool[0] + 12
    output = [str(x) for x in cool]
    print(output)
    g.write(output[0] + " " + output[1] + "\n")

j.close()
g.close()