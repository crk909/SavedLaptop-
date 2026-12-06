class_name Player

extends CharacterBody2D

var speed = 300

func get_input_direction():
	var direction = Input.get_vector("left","right", "up", "down")
	velocity = direction * speed

func _physics_process(delta):
	print(delta)
	get_input_direction()
	move_and_slide()
