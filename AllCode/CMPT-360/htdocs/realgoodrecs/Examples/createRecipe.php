<?php

//Include Config to set $link
require_once "config.php";

//Prepare search
$stcreate = $link->prepare("INSERT INTO recipe (`Ingredients`, `Instructions`, `Time`, `Difficulty`, `Name`, `Creator_ID`) VALUES (?,?,?,?,?,?)");

$recingreds = "1 lemon;1/2 cup sugar;1 L water";
$recInstrucs = "Juice lemon into water;Add sugar;mix well";
$recTime = 1;
$recDiff = 1;
$recname = "Lemonade";
$recCreator = 2;
$stcreate->bind_param("ssiisi",  $recingreds, $recInstrucs, $recTime, $recDiff, $recname, $recCreator);

$stcreate->execute();



?>
