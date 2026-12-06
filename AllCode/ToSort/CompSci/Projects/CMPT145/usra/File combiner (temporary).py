import glob

resultFile = open("CompiledRedditComments.txt", 'a+')
x = 0



for name in glob.glob('Reddit/Comments/*'):
    with open(name, 'r') as readFile:
        resultFile.write(readFile.read())
    x += 1
    print(x)

