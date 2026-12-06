<?php

//Include Config to set $link
require_once "config.php";

//Prepare search
$stupdate = $link->prepare("UPDATE recipe SET difficulty=? WHERE recipe_ID=?");

$wantedID = 1;
$newDiff = 3;
$stupdate->bind_param("ii", $newDiff, $wantedID);

$stupdate->execute();

?>

