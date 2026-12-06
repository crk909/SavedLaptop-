numf = ["Sanna 1 16/03",
         "Simon 2 16/03",
         "Saga 3 14/10"]
like = {}
date = {}

for line in numf:
    cur = line.split(" ")
    if cur[2] in date.keys():
        if int(cur[1]) > like.get(cur[0]):
            date.update({cur[2]: cur[0]})
            like.update({cur[0]: cur[1]})
    else:
        date[cur[2]] = cur[0]
        like[cur[0]] = cur[1]

for i in like.values().sorted():
    print(i)