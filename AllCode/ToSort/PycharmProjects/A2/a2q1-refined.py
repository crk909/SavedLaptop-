# Corbin Knipfel, 11232884, crk909, CMPT 145, Lab05
import numpy as np


def read_file(file_name):
    temp_list = []
    f = open(file_name,'r')
    for line in f:
        if not line.strip() == "":  # Files having blank lines was causing problems, this skips those lines entirely
            temp_list.append([int(x) for x in line.strip().split(" ") if x != "" ])
            # If statement fixes issue with multiple spaces between nums
    return np.array(temp_list)


def check_chunk(chunk):
    chunk = sorted(list(chunk))
    if chunk == [1,2,3,4,5,6,7,8,9]:  # Each row,column,block must be composed of exactly this list, so this tests that
        return True
    return False


def test_sudoku(array):
    for i in array:
        if not check_chunk(i):
            return False
    for j in range(len(array)):
        if not check_chunk(array[:, j]):
            return False
    for m in range(0, 7, 3):
        for n in range(0, 7, 3):
            block = (array[m:m + 3, n:n + 3])
            temp_list = []
            for num in block:
                temp_list.extend(list(num))
            if not check_chunk(temp_list):
                return False
    return True


file = "sudoku_3.txt"  # Change this to file to be tested
if test_sudoku(file):
    print("This is a valid sudoku")
else:
    print("This is not a valid sudoku")