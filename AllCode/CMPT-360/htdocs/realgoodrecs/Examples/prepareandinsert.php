<?php
// Include config file
require_once "config.php";

mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);

/* Non-prepared statement */
//$link->query("DROP TABLE IF EXISTS test");
//$link->query("CREATE TABLE test(id INT, label TEXT)");

/* Prepared statement, stage 1: prepare */
$stmt = $link->prepare("INSERT INTO users(username,password) VALUES (?, ?)");

/* Prepared statement, stage 2: bind and execute */
$username = "BentonPeters";
$password = 'Peachy';
$stmt->bind_param("ss", $username, $password); // "is" means that $id is bound as an integer and $label as a string

$stmt->execute();