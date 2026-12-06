	.data
prompt:	.asciiz "Enter the number to calculate the Nth Harmonic number:\n"
outMessage:	.asciiz	"\nThe value of this the nth harmonic number summed from 1/n to 1/1 is:\n"

	.text
main:
	li $v0, 4		#Print the string for the prompt
	la $a0, prompt
	syscall

	li $v0, 5		#Read in the integer given
	syscall

	move $s0, $v0		#Store the number read into s1. This is i
	
	li $t0, 1
	mtc1 $t0, $f0		#Setup a floating register to hold 1.0 in single precision
	cvt.s.w $f0, $f0

	mtc1 $zero, $f3		#Initialize floating point register to keep summation 
	cvt.s.w $f3, $f3

loop:	mtc1 $s0, $f1		#Move value to floating register and convert to float
	cvt.s.w $f1, $f1	
	
	div.s $f2, $f0, $f1	#Store value of 1/i into another register
	
	add.s $f3, $f3, $f2	#Add result to the summation of previous results

	addi $s0, $s0, -1	#Increment loop condition
	
	beqz $s0, exit		#End if loop condition is 0, continue otherwise
	
	j loop

exit:
	li $v0, 4		#Print the output formatting string
	la $a0, outMessage
	syscall

	li $v0, 2		#Output value calculated
	mov.s $f12, $f3
	syscall
	
	li $v0, 10		#End execution
	syscall