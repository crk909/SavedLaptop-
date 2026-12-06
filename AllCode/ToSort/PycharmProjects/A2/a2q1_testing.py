# Corbin Knipfel, 11232884, crk909, CMPT 145, Lab 05

import a2q1 as sudoku
import numpy as np

check_chunk_suite = [
    {"inputs" : [1,3,5,2,7,5,4,8,9],
     "outputs": False,
     "reason" : "Testing list with a one wrong number"},
    {"inputs" : [1,3,5,2,7,6,4,8,9,6],
     "outputs": False,
     "reason" : "Testing list with every number, but wrong length"},
    {"inputs" : [2,2,4,6,7,4,2,3],
     "outputs": False,
     "reason" : "Testing list that is too short"},
    {"inputs" : np.array([1,2,3,5,5,6,7,8,9]),
     "outputs": False,
     "reason" : "Testing array with a one wrong number"},
    {"inputs" : ['1','2','3','4','5','6','7','8','9'],
     "outputs": False,
     "reason" : "Testing list with non-integer characters"},
    {"inputs" : np.array([3,6,5,2,1,8,7,4,9]),
     "outputs": True,
     "reason" : "Testing array with correct integers 1-9"},
    {"inputs" : [1,3,5,2,7,6,4,8,9],
     "outputs": True,
     "reason" : "Testing list with correct integers 1-9"}
    ]

for test in check_chunk_suite:
    input = test["inputs"]
    result = sudoku.check_chunk(input)
    if result != test["outputs"]:
        print("Error occured on check_chunk() with inputs:",input, "  returned:",result,"Reason:",test["reason"])

# The other functions all work together, so I will test them seperately, though they need to use read_file() for input

implementation_suite = [
    {"inputs" : sudoku.read_file("sudoku_0.txt"),
     "outputs": True,
     "reason" : "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_1.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_2.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_3.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_4.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_5.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_6.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_7.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_8.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("sudoku_9.txt"),
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_0.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_1.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_2.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_3.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_4.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_5.txt"),
     "outputs": False,
     "reason": "Testing sudoku with one row being all 1's"},
    {"inputs": sudoku.read_file("pseudoku_6.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_7.txt"),
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": sudoku.read_file("pseudoku_8.txt"),
     "outputs": False,
     "reason": "Testing file with negative number"},
    {"inputs": sudoku.read_file("pseudoku_9.txt"),
     "outputs": False,
     "reason": "Testing file with irregular spacing between numbers"},
    # Created another case to help test
    {"inputs": np.array([[6, 1, 7, 3, 2, 5, 4, 8, 9],
[8, 4, 2, 9, 1, 6, 5, 7, 3],
[5, 9, 3, 4, 8, 7, 0, 1, 6],
[7, 6, 9, 8, 5, 3, 1, 2, 4],
[2, 3, 4, 6, 7, 1, 9, 5, 8],
[1, 10, 5, 2, 4, 9, 6, 3, 7],
[3, 7, 1, 5, 9, 4, 8, 6, 2],
[9, 5, 8, 7, 6, 2, 3, 4, 1],
[4, 2, 6, 1, 3, 8, 7, 9, 5]]),
     "outputs": False,
     "reason": "Testing sudoku with some numbers not between 1 and 9"},

]

# Testing rows

for test in implementation_suite:
    input = test["inputs"]
    results = sudoku.test_rows(input)
    if results != test["outputs"]:
        print("Error occured on test_rows for file:", input, "returned: ", results, "reason: ",test["reason"])

# Testing columns

for test in implementation_suite:
    input = test["inputs"]
    results = sudoku.test_columns(input)
    if results != test["outputs"]:
        print("Error occured on test_columns for file:", input, "returned: ", results, "reason: ",test["reason"])

# Testing blocks

for test in implementation_suite:
    input = test["inputs"]
    results = sudoku.test_blocks(input)
    if results != test["outputs"]:
        print("Error occured on test_blocks for file:", input, "returned: ", results, "reason: ",test["reason"])

# Testing entire program (Really just test_sudoku, which calls all other functions

final_suite = [
    {"inputs" : "sudoku_0.txt",
     "outputs": True,
     "reason" : "Testing valid sudoku"},
    {"inputs": "sudoku_1.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_2.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_3.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_4.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_5.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_6.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_7.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_8.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "sudoku_9.txt",
     "outputs": True,
     "reason": "Testing valid sudoku"},
    {"inputs": "pseudoku_0.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_1.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_2.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_3.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_4.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_5.txt",
     "outputs": False,
     "reason": "Testing sudoku with one row being all 1's"},
    {"inputs": "pseudoku_6.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_7.txt",
     "outputs": False,
     "reason": "Testing invalid sudoku"},
    {"inputs": "pseudoku_8.txt",
     "outputs": False,
     "reason": "Testing file with negative number"},
    {"inputs": "pseudoku_9.txt",
     "outputs": False,
     "reason": "Testing file with irregular spacing between numbers"},
    # Created some more files to help test other cases (Will not run without those files
    {"inputs": "sudoku_10.txt",
     "outputs": True,
     "reason": "Testing for blank lines interrupting correct sudoku"},
    {"inputs": "pseudoku_10.txt",
     "outputs": False,
     "reason": "Testing for too few integers in one row"}

]


for test in final_suite:
    input = test["inputs"]
    full_results = sudoku.test_sudoku(input)
    if full_results != test["outputs"]:
        print("Error occured on full implementation testing with file: ", input, " returned:",full_results,"Reason:",test["reason"])


