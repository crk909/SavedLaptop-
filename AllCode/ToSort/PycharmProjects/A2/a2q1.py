# Corbin Knipfel, 11232884, crk909, CMPT 145, Lab05
import numpy as np


def read_file(file_name):
    """
    Purpose: Take an input file and convert its data into a 2D array to be used by the other parts of the program
    Pre-conditions: String containing name of a file present in the environment
                File corresponding to name should contain 9 rows of 9 single-digit integers
    Post-conditions: None
    Return: 2D array with shape 9 x 9 with a single-digit integer at each position
    """
    temp_list = []
    f = open(file_name,'r')
    for line in f:
        if not line.strip() == "":  # Files having blank lines was causing problems, this skips those lines entirely
            line_list = [int(x) for x in line.strip().split(" ") if x != ""]
            if len(line_list) != 9:
                return np.array([])
            temp_list.append(line_list)
            # If statement fixes issue with multiple spaces between nums
    f.close()
    return np.array(temp_list)


def check_chunk(chunk):
    """
    Purpose: Checks a given section to confirm that it meets the conditions of being a valid sudoku
            If the chunk fails the test it will set the
    Pre-conditions: Slice of array or list containing 9 integers
    Post_conditions: None
    Return: Will return boolean value telling whether or not the chunk contains 1 through 9 in it
    """
    chunk = sorted(list(chunk))
    if chunk == [1,2,3,4,5,6,7,8,9]:  # Each row,column,block must be composed of exactly this list, so this tests that
        return True
    return False


def test_rows(array):
    """
    Purpose: Splits the array into 9 integer chunks by rows, in order to pass them into the test function
    Pre-conditions: 9 x 9 array containing integers
    Post-conditions: None
    Return: If any of the check_chunk() calls returned False, return False, otherwise returns True
    """
    for i in array:
        if not check_chunk(i):
            return False
    return True


def test_columns(array):
    """
    Purpose: Splits the array into 9 integer chunks by columns, in order to pass them into the test function
    Pre-conditions: 9 x 9 array containing integers
    Post-conditions: None
    Return: If any of the check_chunk() calls returned False, return False, otherwise returns True
    """
    for j in range(len(array)):
        if not check_chunk(array[:,j]):
            return False
    return True


def test_blocks(array):
    """
    Purpose: Splits the array into 9 integer chunks by rows, in order to pass them into the test function
    Pre-conditions: 9 x 9 array containing integers
    Post-conditions: None
    Return: If any of the check_chunk() calls returned False, return False, otherwise returns True
    """
    for m in range(0,7,3):
        for n in range(0,7,3):
            block = (array[m:m+3,n:n+3])
            temp_list = []
            for num in block:
                temp_list.extend(list(num))
            if not check_chunk(temp_list):
                return False
    return True


def test_sudoku(file_name):
    """
    Purpose: Calls the other functions that test the rows, columns, and blocks
    Pre-conditions: 9 x 9 array containing integers
    Post-conditions: None
    Return: Boolean value representing if it is a valid sudoku
    """
    sudoku_array = (read_file(file_name))
    if np.array_equal(np.array([]),sudoku_array):
        return False # This stops the function from running the tests if the layout of the file was not 9 x 9
    valid_rows = test_rows(sudoku_array)
    valid_columns = test_columns(sudoku_array)
    valid_blocks = test_blocks(sudoku_array)
    return valid_rows and valid_blocks and valid_columns


# Comment below out for testing

file = "sudoku_3.txt"   # Change this to file to be tested
if test_sudoku(file):
    print("yes")
else:
    print("no")



