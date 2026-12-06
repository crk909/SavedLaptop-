# Corbin Knipfel , 11232884, crk909, CMPT 145, Lab 05

import Statistics as Stat

#####################################################################
# test Statistics.create()

test_create = [
    {'inputs' : [],
     'outputs':[0, 0, None, None],                                           # new code
     'reason' : 'Checking initial values'},
]

for t in test_create:
    args_in = t['inputs']
    expected = t['outputs']

    thing = Stat.create()

    if thing['count'] != expected[0]:
        print('Error in create(): expected count', expected[0],
              ' but found ', thing['count'], '--', t['reason'])

    if thing['avg'] != expected[1]:
        print('Error in create(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])

    if thing['max'] != expected[2]:                                                         # new code
        print('Error in create(): expected max', expected[2], ' but found ', thing['max'], '--', t['reason'])

    if thing['min'] != expected[3]:                                                         # new code
        print('Error in create(): expected min', expected[3], ' but found ', thing['min'], '--', t['reason'])


#####################################################################
# test Statistics.add()
# these are integration tests

test_add = [                                                   # new code - added max and min values to tested outputs
    {'inputs' : [0],    # Value to be added
     'outputs':[1, 0, 0, 0], # [count, avg, max, min]
     'reason' : 'No change to avg'},
    {'inputs' : [1],
     'outputs':[1, 1, 1, 1],
     'reason' : "Testing for positive integer input"},
    {'inputs': [-1],
     'outputs': [1, -1, -1, -1],
     'reason': "Testing for negative integer input"},
    {'inputs': [0.1],
     'outputs': [1, 0.1, 0.1, 0.1],
     'reason': "Testing for floating point input"},
    {'inputs': [-0.3],
     'outputs': [1, -0.3, -0.3, -0.3],
     'reason': "Testing for negative floating point input"},
    {'inputs': [4125098],
     'outputs': [1, 4125098, 4125098, 4125098],
     'reason': "Testing for large integer input"},
    {'inputs': [0.423654],
     'outputs': [1, 0.423654, 0.423654, 0.423654],
     'reason': "Testing for many places after decimal point in floating point number"}
]

for t in test_add:
    args_in = t['inputs']
    expected = t['outputs']

    thing = Stat.create()

    Stat.add(thing, args_in[0])

    if thing['count'] != expected[0]:
        print('Error in add(): expected count', expected[0],
              ' but found ', thing['count'], '--', t['reason'])

    if thing['avg'] != expected[1]:
        print('Error in add(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])

    if thing['max'] != expected[2]:                           # new code
        print('Error in add(): expected max', expected[2], ' but found ', thing['max'], '--', t['reason'])

    if thing['min'] != expected[3]:                           # new code
        print('Error in add(): expected min', expected[3], ' but found ', thing['min'], '--', t['reason'])


#####################################################################
# Testing Statistics.mean()

test_mean = [
    {'inputs' : [0,0,0,0,0],    # data values to be added
     'outputs':[5, 0],          #[count, avg]
     'reason' : 'All zeroes'},
    {'inputs' : [0],    # single value to be added
     'outputs':[1, 0], # [count, avg]
     'reason' : 'No change to avg'},
    {'inputs' : [1],
     'outputs':[1, 1],
     'reason' : "Testing for when count and avg are equal"},
    {'inputs': [3, 3, 3, 3],
     'outputs': [4, 3],
     'reason': "Testing for multiple additions of the same number as avg"},
    {'inputs': [4, 4, 4, 0],
     'outputs': [4, 3],
     'reason': "Testing for avg different than any of the inputs"},
    {'inputs': [0.2, 0.5, 0.8],
     'outputs': [3, 0.5],
     'reason': "Testing for floating point avg"},
    {'inputs': [-5, -3],
     'outputs': [2, -4],
     'reason': "Testing for negative avg"},
    {'inputs': [-3, 4],
     'outputs': [2, 0.5],
     'reason': "Testing for mix of positive and negative integers as inputs"},
    {'inputs': [-3.5, 1.5, 2, 6],
     'outputs': [4, 1.5],
     'reason': "Testing for mix of positive and negative integers and floating point numbers as inputs"},
    {'inputs': [-3.5, 1.5, 2],
     'outputs': [3, 0],
     'reason': "Testing for avg of 0 without any zeroes as input"},

]


for t in test_mean:
    args_in = t['inputs']
    expected = t['outputs']

    # create the Statistics data structure
    thing = Stat.create()
    # add the give values to the
    for val in args_in:
        Stat.add(thing, val)

    # now call mean()
    result = Stat.mean(thing)

    # we'll open the data structure in these tests
    # check the count
    if thing['count'] != expected[0]:
        print('Error in add(): expected count', expected[0],
              ' but found ', thing['count'], '--', t['reason'])

    # check the ave
    if abs(thing['avg'] - expected[1]) > 0.000001:

        print('Error in add(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])

    # check the result of mean()
    if abs(result - expected[1]) > 0.000001:
        print('Error in mean(): expected avg', expected[1],
              ' but found ', result, '--', t['reason'])


#####################################################################
# Testing Statistics.count()

test_count = [
    {'inputs': [],
     'outputs': 0,
     'reason': 'Testing no input'},
    {'inputs': [0],
     'outputs': 1,
     'reason': 'Testing single zero input'},
    {'inputs': [12, 5, 1, 23, 5, 21],
     'outputs': 6,
     'reason': 'Testing larger count'},
    {'inputs': [0] * 1000,
     'outputs': 1000,
     'reason': 'Testing single zero input'},
    {'inputs': [4.7, 3.1],
     'outputs': 2,
     'reason': 'Testing floats as input'}
]

for test in test_count:
    args_in = test['inputs']
    expected = test['outputs']

    thing = Stat.create()

    for val in args_in:
        Stat.add(thing,val)

    result = Stat.count(thing)

    if result != expected:
        print('Error in count(): expected count', expected,
              ' but found ', result, '--', test['reason'])


#####################################################################
# Testing Statistics.max()

test_max = [
    {'inputs': [],
     'outputs': None,
     'reason': 'Testing no input'},
    {'inputs': [1],
     'outputs': 1,
    'reason': 'Testing for single input, which should be max'},
    {'inputs': [3,1,2,0,1],
     'outputs': 3,
    'reason': 'Testing for first number input being the max'},
    {'inputs': [3,5,2,0,5,2,5],
     'outputs': 5,
    'reason': 'Testing for many copies of the max'},
    {'inputs': [3,5.4,4,6.73],
     'outputs': 6.73,
    'reason': 'Testing for floating point max'},
    {'inputs': [-3,-6,-4],
     'outputs': -3,
    'reason': 'Testinf for negative max'}
]


for test in test_max:
    args_in = test['inputs']
    expected = test['outputs']

    thing = Stat.create()

    for val in args_in:
        Stat.add(thing,val)

    result = Stat.maximum(thing)

    if result != expected:
        print('Error in maximum(): expected max', expected,
              ' but found ', result, '--', test['reason'])


#####################################################################
# Testing Statistics.min()

test_min = [
    {'inputs': [],
     'outputs': None,
     'reason': 'Testing for no input'},
    {'inputs': [3],
     'outputs': 3,
    'reason': 'Testing for single input being min'},
    {'inputs': [3,3,3,3],
     'outputs': 3,
    'reason': 'Testing for many copies of the min'},
    {'inputs': [3.3,1.4,6],
     'outputs': 1.4,
    'reason': 'Testing for floating point being min'},
]

for test in test_min:
    args_in = test['inputs']
    expected = test['outputs']

    thing = Stat.create()

    for val in args_in:
        Stat.add(thing,val)

    result = Stat.minimum(thing)

    if result != expected:
        print('Error in minimum(): expected min', expected,
              ' but found ', result, '--', test['reason'])


#####################################################################
# Unit testing

# Adds multiple numbers at once, and then asks for return from .count(), .max(), .min() .mean()

test_mean = [                                            # new code - Added min and max to outputs
    {'inputs' : [0, 0, 0, 0, 0],    # data values to be added
     'outputs':[5, 0, 0, 0],          # [count, avg, max, min]
     'reason' : 'Testing All zeroes'},
    {'inputs' : [0],
     'outputs':[1, 0, 0, 0],
     'reason' : 'Testing single zero input'},
    {'inputs' : [1],
     'outputs':[1, 1, 1, 1],
     'reason' : "Testing for when count, avg, min and max are equal"},
    {'inputs': [3, 3, 3, 3],
     'outputs': [4, 3, 3, 3],
     'reason': "Testing for many occurences of same number"},
    {'inputs': [4, 4, 4, 0],
     'outputs': [4, 3, 4, 0],
     'reason': "Testing for multiple of same number and different number"},
    {'inputs': [0.2, 0.5, 0.8],
     'outputs': [3, 0.5, 0.8, 0.2],
     'reason': "Testing for floating point inputs"},
    {'inputs': [2, 0.5, 3.5],
     'outputs': [3, 2.0, 3.5, 0.5],
     'reason': "Testing for mix of floating point and integer inputs"},
    {'inputs': [-5, -3],
     'outputs': [2, -4, -3, -5],
     'reason': "Testing for negative inputs"},
    {'inputs': [-3, 4],
     'outputs': [2, 0.5, 4, -3],
     'reason': "Testing for mix of positive and negative integers as inputs"},
    {'inputs': [-3.5, 1.5, 2, 6],
     'outputs': [4, 1.5, 6, -3.5],
     'reason': "Testing for mix of positive and negative integers and floating point numbers as inputs"},
    {'inputs': [],
     'outputs': [0, 0, None, None],
     'reason': "Testing for no inputs"}
]


for t in test_mean:
    args_in = t['inputs']
    expected = t['outputs']

    thing = Stat.create()

    # add the given values to the
    for val in args_in:
        Stat.add(thing, val)

    # now call mean()
    mean_result = Stat.mean(thing)                                # new code
    max_result = Stat.maximum(thing)                            # Added testing of each of the other functions
    min_result = Stat.minimum(thing)
    count_result = Stat.count(thing)


    if thing['count'] != expected[0]:
        print('Error in add(): expected count', expected[0],
              ' but found ', thing['count'], '--', t['reason'])

    # check the ave
    if abs(thing['avg'] - expected[1]) > 0.000001:

        print('Error in add(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])

    if thing['max'] != expected[2]:                                             # new code
        print('Error in add(): expected max', expected[2],
              ' but found ', thing['max'], '--', t['reason'])

    if thing['min'] != expected[3]:                                             # new code
        print('Error in add(): expected min', expected[2],
              ' but found ', thing['min'], '--', t['reason'])




# If it passes those, add() works and sets the values that should be returned by the other functions
# To test the other functions, simply checking that they are returning the correct values is sufficient testing

    # Check the return of count()                                               # new code
    if count_result != expected[0]:
        print('Error in count(): expected count', expected[0],
              ' but found ', count_result, '--', t['reason'])

    # Check the return of mean()
    if mean_result != expected[1]:                                              # new code
        print('Error in mean(): expected avg', expected[1],
              ' but found ', mean_result, '--', t['reason'])

    # Check the return of min()
    if max_result != expected[2]:                                               # new code
        print('Error in maximum(): expected max', expected[2],
              ' but found ', max_result, '--', t['reason'])

    # Check the return of min()
    if min_result != expected[3]:                                               # new code
        print('Error in minimum(): expected min', expected[3],
              ' but found ', min_result, '--', t['reason'])

print('*** Test script completed ***')