# Corbin Knipfe. 11232884, crk909, CMPT 145, Lab 05

import a3q3 as Experiment


#######################################################
# Testing create()

test_create = [
    {'inputs' : "sequences1.txt",
     'outputs': ['ATGATGATGGCG','GGCATATCCGGATACC', 'TAGCTAGCCCGC'],
     'reason' : "Testing create function on base file" },
    {'inputs' : "create_test1.txt",
     'outputs': ['ATGATGATTGC','GGCATATTATGACTGT', 'TAGCTAGCCCGC'],
     'reason' : "Testing removal of non ACGT characters" },
    {'inputs' : "create_test2.txt",
     'outputs': ['ATGATGATTGCAT','GGCATATTACATGACTGT', 'TAGCTAGCCCGC'],
     'reason' : "Testing for input file with blank lines between useful lines" },
    {'inputs' : "create_test3.txt",
     'outputs': [],
     'reason' : "Testing for no genes input" }
]


for test in test_create:
    input = test['inputs']
    expected = test['outputs']
    result = Experiment.create(input)
    if result != expected:
        print('Error on function create(). Returned', result, ' for expected ', expected, 'reason for test: ', test['reason'])


#######################################################
# Testing display()
# Very little to test, since the contents of the input do not matter, just the amount of inputs

test_display = [
   {'inputs' : ['ATGATGATTGCAT','GGCATATTACATGACTGT', 'TAGCTAGCCCGC'],
    'outputs': ">1\nATGATGATTGCAT\n>2\nGGCATATTACATGACTGT\n>3\nTAGCTAGCCCGC",
    'reason' : 'Testing standard case'},
    {'inputs': [],
     'outputs': "",
     'reason': 'Testing no input'},
    {'inputs': ["ATTACCACATGG"],
     'outputs': ">1\nATTACCACATGG",
     'reason': 'Testing with single input'},
    {'inputs': ["ATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGG"],
     'outputs': ">1\nATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGGATTACCACATGG",
     'reason': 'Testing very long gene'}
]

# ">" + str(i+1) + "\n" + sequences[i] + "\n"

for test in test_display:
    input = test["inputs"]
    expected = test['outputs']
    result = Experiment.display(input)
    if result != expected:
        print("Error in function display(). Expected return ", expected, " but got ", result, "instead. Reason: ", test['reason'])


######################################################
# Testing numSequences()

test_numSequences = [
    {'inputs': [],
     'outputs': 0,
     'reason': 'Testing no input'},
    {'inputs': ["CATCATCAT"],
     'outputs': 1,
     'reason': 'Testing 1 sequence'},
    {'inputs': ["CAT", "CAT", "CAT", "CAT", "CAT", "CAT"],
     'outputs': 6,
     'reason': 'Testing a normal number of sequences'},
    {'inputs': ["A"] * 1312,
     'outputs': 1312,
     'reason': 'Testing a much more significant number of sequences'},
]

for test in test_numSequences:
    input = test['inputs']
    expected = test['outputs']
    result = Experiment.numSequences(input)
    if result != expected:
        print("Error in function numSequences(). Expected return ", expected, " but got ", result, "instead. Reason: ", test['reason'])


######################################################
# Testing averageLength()



test_averageLength = [
    {'inputs': [],
     'outputs': 0,
     'reason': 'Testing no input'},
    {'inputs': ["ACAT"],
     'outputs': 4,
     'reason': 'Testing one sequence as input'},
    {'inputs': ["ACATTA", "ATATATTCCACGG", "ACCCATGAC", "ACAT"],
     'outputs': 8,
     'reason': 'Testing input with sequences of various langth'},
    {'inputs': ["ATTACT", "CAT"],
     'outputs': 4,
     'reason': 'Testing input with average being a float. Should be rounding down'},
]

for test in test_averageLength:
    input = test['inputs']
    expected = test['outputs']
    result = Experiment.averageLength(input)
    if result != expected:
        print("Error in function averageLength(). Expected return ", expected, " but got ", result, "instead. Reason: ", test['reason'])


#######################################################
# Testing lengthDistribution()

test_lengthDistribution = [
    {'inputs': [],
     'outputs': {},
     'reason': 'Testing no input'},
    {'inputs': ["A"],
     'outputs': {1:1},
     'reason': 'Testing single input'},
    {'inputs': ["ATTA", "GATT", "TACT", "CATA", "ATAT"],
     'outputs': {4:5},
     'reason': 'Testing one length repeated many times'},
    {'inputs': ["ATAC", "ATACT", "ATTACTAT", "ATATTACAAAG", "GATA"],
     'outputs': {4:2, 5:1, 8:1, 11:1},
     'reason': 'Testing various lengths in input'},

]


for test in test_lengthDistribution:
    input = test['inputs']
    expected = test['outputs']
    result = Experiment.lengthDistribution(input)
    for key in result:
        if result[key] != expected[key]:
            print("Error on lengthDistribution(). Expected return ", expected, " but got ", result, "instead. Reason: ", test['reason'])


########################################################
# Testing averageGCcount()

test_averageGCcount = [
    {'inputs': [],
     'outputs': 0,
     'reason': 'Testing no input'},
    {'inputs': ["ATATATTTATTTAT"],
     'outputs': 0.0,
     'reason': 'Testing input with no GC in it'},
    {'inputs': ["GCGCCCGCGC"],
     'outputs': 100.0,
     'reason': 'Testing input with only GC in it'},
    {'inputs': ["ATA", "GCGCGGGGCG"],
     'outputs': 50.0,
     'reason': 'Testing input with one list of all GC, and one with all AT'},
    {'inputs': ["ATTA", "GCGG", "GATGA"],
     'outputs': 46.67,
     'reason': 'Testing for various different GC percentages'},
    {'inputs': ['GATAC', 'GATAG'],
     'outputs': 40.0,
     'reason': 'Testing two inputs with different average GC counts'},




]

for test in test_averageGCcount:
    input = test['inputs']
    expected = test['outputs']
    result = Experiment.averageGCcontent(input)
    if result != expected:
        print('Error on averageGCcount(). Expected return ', expected, " but got ", result, "instead. Reason: ", test['reason'])

#######################################################
# Testing removeLowQuality

test_removeLowQuality = [
    {'inputs': [[],55,65],
     'outputs': [],
     'reason': 'Testing empty list input'},
    {'inputs': [["ATGTATGG","GAGAGAGAGA","CGAGCGAGAG"],40,60],
     'outputs': ["GAGAGAGAGA"],
     'reason': 'Testing input that should cut some of the sequences'},
    {'inputs': [["ATGTATGG","GAGAGAGAGA","CGAGCGAGAG"],55,65],
     'outputs': [],
     'reason': 'Testing input that should cut all of the sequences'},
    {'inputs': [["ATGTATGG","GAGAGAGAGA","CGAGCGAGAG"], 30, 80],
     'outputs': ["ATGTATGG","GAGAGAGAGA","CGAGCGAGAG"],
     'reason': 'Testing input that should cut none of the sequences'}
]

for test in test_removeLowQuality:
    input = test['inputs']
    expected = test['outputs']
    Experiment.removeLowQuality(input[0],input[1],input[2])
    result = input[0]
    if result != expected:
        print("Error on removeLowQuality(). Expected result", expected, " but result was ", result, "intstead. Reason: ", test["reason"])



