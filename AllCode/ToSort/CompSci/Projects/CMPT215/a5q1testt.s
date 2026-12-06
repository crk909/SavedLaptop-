	.data
took:	.asciiz "Got to loop\n"
notook:	.asciiz "Did not take loop\n"		

	.text
main:
	li $s1, 1 
	li $s3, 6 
	add $s4, $zero, $zero 
outer_loop: 
	li $s2, 2 
	andi $s5,$s1,1 
	beqz $s5,inner_loop 
	add $s2,$s2,$s2 
inner_loop:
	mul $t0, $s2, $s1 
	add $s4, $s4, $t0 
	addi $s2, $s2, -1 
inner_test:
	li $v0, 4
	la $a0, took
	syscall

	bnez $s2, inner_loop 
	
	li $v0, 4
	la $a0, notook
	syscall 

	addi $s1, $s1, 1 
	bne $s1, $s3, outer_loop