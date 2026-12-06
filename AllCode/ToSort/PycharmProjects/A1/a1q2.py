# Corbin Knipfel, 11232884, crk909 , CMPT145, Lab 05


def get_data(n, data):
    """
     Creates a list of user input integers to be charted in the histogram
    :param n: Integer of the number of inputs to take
    :param data: Empty List that the integers will be added to
    :return: LIst containing all of the integers
    """
    data = []
    for i in range(n):
        data.append(int(input('Enter one integer only:')))
    return data


def counting(data):
    """
    Creates a list being the length of integers between the min and max values of the input
    :param data: A list containing the numbers to be plotted on the histogram
    :return: list with integers counting the frequency of numbers appearing
    """
    fsize = the_max - the_min + 1
    frequency = [0]*fsize

    for d in data:
        j = d - the_min
        frequency[j] += 1

    return frequency


def draw_histogram(frequency):
    """
    Prints out the histogram of the input integers
    :param frequency: List of integers representing the frequency of the integers from the input
    :return: No return. Only prints to console
    """
    print("\n\n\n ----------- Histogram ----------------\n")

    for i in range(len(frequency)): #Loops through the indexes of frequency
        print((i+the_min), '*'*frequency[i]) #Prints each row of histogram


data_size = int(input('How many data values?'))
data = get_data(data_size, [])
the_max = max(data)
the_min = min(data)
frequency = counting(data)
draw_histogram(frequency)

