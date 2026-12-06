	.data

intro:  .asciiz "This is a linked list of nodes containing ordered integers.\n"
prompt: .asciiz "Enter I for insert or D for delete followed by the associated integer.\n"
outList:	.asciiz "\nOutputting order of linked nodes:\n"
	
	.align 2
list:	.space 200
freed: 	.word 0
linked: .word 0

	.text

main: 	li $v0, 4	#Print the intro string for the program 
	la $a0, intro
	syscall
	
	la $a0, list	#Set address of free as first argument
	li $a1, 25	#Set second argumnet to be 25 for the number of nodes
	jal init

	la $t0, list	#Store address of first node in list into freed
	sw $t0, freed	#Since whole list is initially free list
	sw $zero, linked #Since linked list empty to start, set it to 0
		

again:	li $v0, 4	#Print the prompt for insert or delete
	la $a0, prompt
	syscall

	li $v0, 12	#Read character from user input
	syscall

	li $t1, 68  	 #Check for D as input character
	beq $t1, $v0, inputD

	li $t1, 73	#Check for I as input character
	beq $t1, $v0, inputI
	
	j print		#If here, neither insert or delete were called, so print list and exit


inputI:
	li $v0, 5	#Read in integer to perform insert on
	syscall

	move $a0, $v0	#Load integer into the first argument
	la $a1, linked	#Load second and third arguments
	la $a2, freed
		
	jal insert

	j again
	
inputD:
	li $v0, 5	#Read in integer to perform delete on
	syscall

	move $a0, $v0	#Load integer into the first argument
	la $a1, linked	#Load second and third arguments
	la $a2, freed

	jal delete
	
	j again

print:
	li $v0, 4	#Print string telling that list will be printed
	la $a0, outList
	syscall

	lw $t0, linked	#Get the address of the first node of the linked list
ploop:
	beqz $t0, exit	#If there is no node, exit	
	
	li $v0, 1	#Print value stored in the currently visited node
	lw $a0, 0($t0)
	syscall

	li $v0, 11	#Print line return so next int will be on following line
	la $a0, 10	
	syscall	

	lw $t0, 4($t0)	#Move to next node
	j ploop

exit:
	li $v0, 10
	syscall
 



		# procedure to insert a node into a linked list. 
		# procedure arguments as follows
		#   $a0 - integer value to be added to list
		#   $a1 - Address of word that contains address of first node in linked list
		#   $a2 - Address of word that contains address of first node in free list
insert:
	addiu $sp, $sp, -4	#Store return address onto stack
	sw $ra, 0($sp)

	addiu $sp, $sp, -4	#Store s0 so it can be used
	sw $s0, 0($sp)	

	addiu $sp, $sp, -4	#Store insert value into stack
	sw $a0, 0($sp)

	move $s0, $a0		#Temp store for insert value

	move $a0, $a2		#Get new node and store it in $s0
	jal alloc
	
	move $t5, $s0		#Store insert value in t5
	move $s0, $v0		#Copy new node to s0

	beqz $s0, popRet	#If 0, cannot insert
	
	lw $t0, 0($a1)		#Get first node of linked list
	beqz $t0, inFirst	#Handle case where linked is empty

	lw $t2, 0($t0)		#Get int value of first node
	
	sub $t3, $t2, $t5	#Store diff in t1
	bgtz $t3, inFirst	#If pass here, then loop until finding spot to insert new node
	beqz $t3, popRet	#If values equal, do not insert


inLoop:	#Loop to find where to insert new node
	lw $t1, 4($t0) 		#Get the address of the next node in t1
	beqz $t1, inAfter	#If none, insert after

	lw $t2, 0($t1)		#Get the value stored in this next node 
	sub $t3, $t2, $t5	#Get diff between them. If not found continue looping
	beqz $t3, popRet	#If they are equal then do not insert
	bgtz $t3, inBetween	#Go to insert between t0 and t1
	
	move $t0, $t1		#Go to next node
	j inLoop	
	

inBetween: #Case to handle inserting new node between two nodes, stored in t0 and t1

	lw $t2, 0($sp)		#Get insert value off of stack
	addiu $sp, $sp, 4
	
	sw $s0, 4($t0)		#Update node before to point to new node
	sw $t1, 4($s0)		#Update new node to point to node after it
	sw $t2, 0($s0)		#Put value in new node

	j insertRet
			

inAfter:	#Case to handle placing value at end of linked list
	#When called, t0 will be holding the current end of the list
	
	lw $t2, 0($sp)		#Get insert value off of stack
	addiu $sp, $sp, 4	

	sw $s0, 4($t0)		#Update old last node to point to new node
	sw $t2, 0($s0)		#Store insert value in new node

	j insertRet


inFirst:	#Case to handle placing value at front of linked list

	lw $t1, 0($a1)		#Get previous first node
	
	lw $t0, 0($sp)		#Get insert value from stack
	addiu $sp, $sp, 4	

	sw $t0, 0($s0)		#Store value into new node
	sw $t1, 4($s0)		#Store pointer to old start of list in second word of node
	
	sw $s0, 0($a1)		#Update address of first node of chain to be new node
	j insertRet
	

popRet:
	addiu $sp, $sp, 4	#Delete from stack
	
	move $a0, $a2		#Free node since it was not inserted
	move $a1, $s0		
	jal free	


insertRet:
	lw $s0, 0($sp)		#Restore value of s0
	addiu $sp, $sp, 4	

	lw $ra, 0($sp)		#Retrieve return address from stack
	addiu $sp, $sp, 4
	
	jr $ra
	





	


		# procedure to delete a node from a linked list
		# procedure arguments as follows
		#   $a0 - integer value to be removed from the list
		#   $a1 - Address of word that contains address of first node in the linked list
		#   $a2 - Address of word that contains address of first node in free list
		# procedure returns address of first node in linked list
delete:
	addiu $sp, $sp, -4	#Store return address onto stack
	sw $ra, 0($sp)

	addiu $sp, $sp, -4	#Store $s0 on stack so it can be used
	sw $s0, 0($sp)

	addiu $sp, $sp, -4	#Store $s1 on stack so it can be used
	sw $s1, 0($sp)

	move $s0, $a0		#Store value to delete into saved variable
	move $s1, $a1		#Store word holding first node in linked list into $s1

	beqz $s1, deleteRet	#If no nodes in linked, then there is nothing to delete, so return

	lw $t1, 0($s1)		#Get first node of linked list
	lw $t0, 0($t1)		#Get value of first node

	sub $t5, $t0, $s0	#Store diff between first nodes value and target value
	beqz $t5, delFirst	#If 0, then value found
	bgtz $t5, deleteRet	#If value in first node larger than target, target not in list

delLoop:
	lw $t2, 4($t1)		#Get next node of linked list
	beqz $t2, deleteRet
	lw $t0, 0($t2)		#Get value of node
	
	sub $t5, $t0, $s0	#Store diff between this nodes value and target value
	beqz $t5, delBetween	#If 0, then value found
	bgtz $t5, deleteRet	#If value in this node larger than target, target not in list	
	
	move $t1, $t2		#Go to next node and repeat
	j delLoop
	

delFirst:			# Case for deleting when target in first node, which is $t1
	
	lw $t6, 4($t1)		#Get address of node that will become the first and store as pointer to linked list
	sw $t6, 0($s1)		

	move $a0, $a2		#Pass pointer to free list as arg1
	move $a1, $t1		#Pass node to delete as arg2
	jal free
	
	j deleteRet


delBetween:			# Case for deleting when target found in other node
				# $t2 will hold node to delete and $t1 will hold previous node

	lw $t6, 4($t2)		#Get value that node to be deleted points to 
	sw $t6, 4($t1) 		#Set previous node to now point to this value instead	

	move $a0, $a2		#Pass pointer to free list as arg1
	move $a1, $t2		#Pass node to delete as arg2
	jal free

	j deleteRet
	
deleteRet:
	lw $s1, 0($sp)		#Restore value of $s1 from stack
	addiu $sp, $sp, 4

	lw $s0, 0($sp)		#Restore value of $s0 from stack
	addiu $sp, $sp, 4

	lw $ra, 0($sp)		#Retrieve return address from stack
	addiu $sp, $sp, 4

	jr $ra


		# procedure init initializes the free list
        	# procedure arguments as follows:
        	#   $a0 - address of block of memory to be used for free list
        	#   $a1 - desired size of free list (number of nodes)
        	# procedure returns pointer to first node in free list
init:	  	move $v0,$a0
	  	blez $a1,init_r
init_l:   	sw $zero,0($a0)
	  	addi $a0,$a0,8
	  	sw $a0,-4($a0)
	  	addi $a1,$a1,-1
	  	bne $zero,$a1,init_l
	  	sw $zero,-4($a0)
init_r:   	jr $ra
		


		# procedure free returns a node to the free list
        	# procedure arguments as follows:
        	#   $a0 - address of word containing the address of the first node in free list
		#   $a1 - address of node that should be added to free list
free:		lw $t0,0($a0)
	  	sw $a1,0($a0)
	  	sw $zero,0($a1)
	  	sw $t0,4($a1)
	  	jr $ra



		# procedure alloc gets a node from the free list
        	# procedure argument as follows:
        	#   $a0 - address of word containing the address of the first node in free list
        	# procedure returns pointer to unlinked node
alloc:		lw $v0,0($a0)
	  	beq $v0,$zero,alloc_r  	#if free list is empty, return 0
	 	lw $t0,4($v0)
	  	sw $t0,0($a0)
	  	sw $zero,4($v0)
alloc_r:  	jr $ra