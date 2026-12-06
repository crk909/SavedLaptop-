# Corbin Knipfel, 11232884, crk909 , CMPT145, Lab 05


def get_data(n, data):
    """
     Creates a list containing the integers to be chart
    :param n:
    :param data:
    :return:
    """
    data = []
    for i in range(n):
        data.append(int(input('Enter one integer only:')))
    return data


def counting(data):
    fsize = the_max - the_min + 1
    frequency = [0]*fsize

    for d in data:
        j = d - the_min
        frequency[j] += 1

    return frequency


def draw_histogram(frequency):
    print("\n\n\n ----------- Histogram ----------------\n")

    for i in range(len(frequency)):
        print((i+the_min), '*'*frequency[i])


data_size = int(input('How many data values?'))
data = get_data(data_size, [])
the_max = max(data)
the_min = min(data)
frequency = counting(data)
draw_histogram(frequency)

