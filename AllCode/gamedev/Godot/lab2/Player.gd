class_name Player

extends CharacterBody2D

@export var speed = 400
@onready var anim

func  _physics_process(delta: float) -> void:
	var input_direction = Input.get_vector("left", "right", "up", "down")
	
	velocity = input_direction * speed
	
	move_and_slide()

	if input_direction.length() > 0.01:
			if anim.animation != "walk":
				anim.play("walk")
			if input_direction.x != 0:
				anim.flip_h = input_direction.x < 0
				
			
