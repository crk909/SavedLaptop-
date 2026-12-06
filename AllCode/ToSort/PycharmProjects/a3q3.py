# Corbin Knipfel, 11232884, crk909, CMPT 145, Lab 05


def create(file_name):
    """
    Purpose:
        Reads a file and creates an abstract data type from it
    Pre-Conditions:
        file_name: String containing name of a file
            The file should contain headers beginning with > before each sequence of genes on new lines
    Post-conditions:
        None
    Return:
         List of strings with each string being a sequence of genes
    """
    sequences = []
    temp_str = ''               # Makes a temp string to store genes in until code finds that gene is done
    f = open(file_name,'r')
    for line in f:
        if line[0] == '>':
            if temp_str != '':
                sequences.append(temp_str)
            temp_str = ''
        else:
            for char in line.strip():
                if char in "GCAT":
                    temp_str += char
    if temp_str != '':
        sequences.append(temp_str)
    f.close()
    return sequences


def display(sequences):
    """
    Purpose:
        Creates and returns a string that can be printed to visually represent the data within
    Pre-conditions:
        sequences: An Experiment record
    Post-conditions:
        None
    Return:
         String that displays the sequences on seperate lines with headers in between each one
    """
    display_string = ""
    for i in range(len(sequences)):
        display_string += (">" + str(i+1) + "\n" + sequences[i] + "\n")
    return display_string[:-1]  # Removes the last new line symbol


def numSequences(sequences):
    """
    Purpose:
        Find the number of sequences within an experiment
    Pre-conditions:
        sequences: An Experiment record
    Post-conditions:
        None
    Return:
        Integer value of how many sequences are stored within the data
    """
    return len(sequences)


def averageLength(sequences):
    """
    Purpose:
        Finds the average length of the sequences within the data
    Pre-conditions:
        sequences: An Experiment record
    Post-conditions:
        None
    Return:
        Integer value containing the rounded average length of a sequence within the data
        If given empty input returns 0
    """
    sum = 0
    count = len(sequences)
    if count == 0:
        return 0
    for gene in sequences:
        sum += len(gene)
    avg = sum//count
    return avg


def lengthDistribution(sequences):
    """
    Purpose:
        Creates a dictionary mapping the lengths of the sequences to how many times that length occurs
    Pre-conditions:
        sequences: An Experiment record
    Post-conditions:
        None
    Return:
        Dictionary with keys being the length of sequences and values being the amount of times that length occurred
    """
    dict = {}
    for gene in sequences:
        length = len(gene)
        if not length in dict:
            dict[length] = 1
        else:
            dict[length] += 1
    return dict


def averageGCcontent(sequences):
    """
    Purpose:
        Finds how much of the input genes are composed of G or C
    Pre-conditions:
        sequences: A list of sequences
            Can be either an Experiment record or a list of strings, as called by removeLowQuality()
    Post-ocnditions:
        None
    Return:
        Floating point value representing percentage of genes made up of G or C
    """
    gc_content = 0
    if len(sequences) == 0:
        return 0
    for i in sequences:
        gc_count = 0
        total_count = 0
        for char in i:
            if char in "GC":
                gc_count += 1
            total_count += 1
        gc_content += gc_count/total_count * 100
    return round(gc_content/len(sequences), 2)


def removeLowQuality(sequences, minCutoff, maxCutoff):
    """
    Purpose:
        Removes sequences from data that do not have GC percentages within given range
    Pre-conditions:
        sequences: An Experiment record
        minCutoff: Int or Float that is the minimum acceptable percentage of GC composition
        maxCutoff: Int or Float that is the maximum acceptable percentage of GC composition
    Post-conditions:
        The sequences that are not within the acceptable range for GC composition are now removed from the data
    Return:
        None
    """
    to_remove = []
    for gene in sequences:
        quality = averageGCcontent([gene])
        if not (quality >= minCutoff and quality <= maxCutoff):
            to_remove.append(gene)
    for gene in to_remove:
        sequences.remove(gene)