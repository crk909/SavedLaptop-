<?php
// Include config file to establish $link as connection
require_once "config.php";

$uname = "%o%";

//Prepare statement
$stmt = $link->prepare("SELECT id, username FROM users WHERE username LIKE ?");
$stmt->bind_param("s", $uname);

$stmt->execute();

$result = $stmt->get_result();


if ($result->num_rows > 0) {
  // output data of each row
  while($row = $result->fetch_assoc()) {
    echo "id: " . $row["id"]. " - Username: " . $row["username"] . "<br>";
  }
} else {
  echo "0 results";
}


?>