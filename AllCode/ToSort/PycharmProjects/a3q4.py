# Corbin Knipfel, 11232884, crk909, CMPT 145, Lab 05

import a3q3 as Experiment


def output(data):
    """
    Purpose:
        Accesses attributes from within data and print them to the console in a given format
    Pre-conditions:
        data: An Experiment record
    Post-conditions:
        Printing various attributes to console in a pre-determined format
    """
    print("     Number of Sequences: ", Experiment.numSequences(data))
    print("     Average GC content: ", Experiment.averageGCcontent(data))
    print("     Average Sequence Length: ", Experiment.averageLength(data))
    print("     Sequence Length Distribution: ", )
    print("         Length: Number of Sequences")
    len_dict = Experiment.lengthDistribution(data)
    for length in len_dict:
        print("         ", length, ": ", len_dict[length])


file = 'sequences2.txt'             # Change file to try different files
minCutoff = 35                      # Change to have different minimum accepted GC percentage
maxCutoff = 40                      # Change to have different maximum accepted GC percentage

created_experiment = Experiment.create(file)
print(" Initial Statistics  ------------------------------")
output(created_experiment)                                                 # Prints attributes for initial data
Experiment.removeLowQuality(created_experiment,minCutoff,maxCutoff)        # Removes data not within constraints
print("\n Removing Sequences with GC content below ", minCutoff, "or above ", maxCutoff)
print(" Updated Statistics  ------------------------------")
output(created_experiment)                                                 # Prints attributes for filtered data
