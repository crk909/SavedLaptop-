import matplotlib.pyplot as plt
import numpy as np

temp = []
f = open("RedditTimes.txt", "r")
times = f.readlines()
y = [int(i[1]) for i in [line.strip().split() for line in times]]
hourly = y[:1753]
hourly.reverse()
f.close()

y = []
hour_counter = 0
sum = 0
for i in hourly:
    if hour_counter == 24:
        y.append(sum)
        hour_counter = 0
        sum = 0
    print(hour_counter, i)
    hour_counter += 1
    sum += i
print(y)


x = np.arange(0, len(y), 1)
plt.plot(x, y, markersize = 10)
plt.title("r/AnimalCrossing Posts by hour since release (EST)")

plt.xlim(0,max(x) + 10)
plt.ylim(0,max(y) + 150)

plt.xlabel = "Hours since release"
plt.ylabel = "# of posts"

plt.show()