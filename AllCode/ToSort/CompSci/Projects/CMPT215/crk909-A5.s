	.data
vowels: .asciiz "aAeEiIoOuU"
	
	.text
main:
	li $s0, 0xFFFF0000	#Load s0 to be first of IO device registers
	li $s1, 0xFFFF0008 	#Load s1 to be third of IO device registers
	li $s3, 0		#Initialize character to null

nextChar:
	li $s2, 1		#Boolean to prevent infinite loop
	
	li $t2, 10 		#Check if last character was newline. If it is end execution
	beq $s3, $t2, exit
	

busyWaitIn:
	lw $t0, 0($s0)		#Wait until character is input
	beqz $t0, busyWaitIn	
	lbu $s3, 4($s0)		#Save character input into s3
	
busyWaitOut:
	lw $t1, 0($s1)		#Wait until ready to output
	beqz $t1, busyWaitOut	
	sb $s3, 4($s1)		#Store saved character to output register
				#This will output the character and reset t1


	
	la $t2, vowels		#Load address of list of vowels to look through to check if vowel
	li $t3, 10

	beqz $s2, nextChar 	#Prevents infinite looping. When 0 it was a vowel and already output twice

vowelLoop:
	lbu $t4, 0($t2)		#Check if is vowel. If it is output again
	beq $t4, $s3, outAgain  #If vowel, output again. If not, check next value
	addi $t2, $t2, 1	#Go to next character. only 1 byte
	addi $t3, $t3, -1	#Decrease loop counter
	bnez $t3, vowelLoop	#Continue looping until reaching end of loop
	j nextChar

outAgain:
	li $s2, 0		#Load s2 to be 0 so it will not loop forever
	j busyWaitOut
	

exit:
	li $v0, 10		#Exit 
	syscall