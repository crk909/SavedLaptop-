# Assignment 3: ADTs and Testing

# This script is a starter file for testing the Statistics ADT

import Statistics as Stat

#####################################################################
# test Statistics.create()
# create() has no parameters, so we only need one test case
# but we can test several things about the statistics data structure

test_create = [
    {'inputs' : [],
     'outputs':[0, 0],
     'reason' : 'Checking initial values'},
]

for t in test_create:
    args_in = t['inputs']       # pointless, but keeps the pattern consistent
    expected = t['outputs']

    # create the Statistics data structure
    thing = Stat.create()

    # we'll open the data structure in these tests
    # check the initial count
    if thing['count'] != expected[0]:
        print('Error in create(): expected count', expected[0],
              ' but found ', thing['count'], '--', t['reason'])

    # check the initial ave
    if thing['avg'] != expected[1]:
        print('Error in create(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])



#####################################################################
# test Statistics.add()
# these are integration tests

test_add = [
    {'inputs' : [0],    # single value to be added
     'outputs':[1, 0], # [count, avg]
     'reason' : 'No change to avg'},
    {'inputs' : [1],
     'outputs':[1, 1],
     'reason' : "Testing for positive integer input"},
    {'inputs': [-1],
     'outputs': [1, -1],
     'reason': "Testing for negative integer input"},
    {'inputs': [0.1],
     'outputs': [1, 0,1],
     'reason': "Testing for floating point input"},
    {'inputs': [-0.3],
     'outputs': [1, -0.3],
     'reason': "Testing for negative floating point input"},
    {'inputs': [4125098],
     'outputs': [1, 4125098],
     'reason': "Testing for large integer input"},
    {'inputs': [0.423654],
     'outputs': [1, 0.423654],
     'reason': "Testing for many places after decimal point in floating point number"}
]

for t in test_add:
    args_in = t['inputs']
    expected = t['outputs']

    # create the Statistics data structure
    thing = Stat.create()

    # now call add()
    Stat.add(thing, args_in[0])

    # we'll open the data structure in these tests
    # check the count
    if thing['count'] != expected[0]:
        print('Error in add(): expected count', expected[0],
              ' but found ', thing['count'], '--', t['reason'])

    # check the ave
    if thing['avg'] != expected[1]:
        print('Error in add(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])



#####################################################################
# test Statistics.mean()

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
     'reason': "Testing for multiple additions of the same number"},
    {'inputs': [4, 4, 4, 0],
     'outputs': [4, 3],
     'reason': "Testing for avg different than any of the inputs"},
    {'inputs': [0.2, 0.5, 0.8],
     'outputs': [3, 0.5],
     'reason': "Testing for floating point inputs"},
    {'inputs': [2, 0.5, 3.5],
     'outputs': [3,2.0],
     'reason': "Testing for mix of floating point and integer inputs"},
    {'inputs': [-5, -3],
     'outputs': [2, -4],
     'reason': "Testing for negative inputs"},
    {'inputs': [-3, 4],
     'outputs': [2, 0.5],
     'reason': "Testing for mix of positive and negative integers as inputs"},
    {'inputs': [-3.5, 1.5, 2, 6],
     'outputs': [4, 1.5],
     'reason': "Testing for mix of positive and negative integers and floating point numbers as inputs"}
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
    if thing['avg'] != expected[1]:
        print('Error in add(): expected avg', expected[1],
              ' but found ', thing['avg'], '--', t['reason'])

    # check the result of mean()
    if result != expected[1]:
        print('Error in mean(): expected avg', expected[1],
              ' but found ', result, '--', t['reason'])

print('*** Test script completed ***')