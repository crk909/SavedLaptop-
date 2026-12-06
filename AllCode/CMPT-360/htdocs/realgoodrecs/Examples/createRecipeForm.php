<?php

//Include Config to set $link
require_once "config.php";

//Should check if loggedin, and if not send to login page
//If not logged in:
    //header("location: login.php");


//Define variables
$recingreds = $recInstrucs = $recname = "";
$recCreator = $recDiff = $recTime = 0;
$recingreds_err = $recInstrucs_err = $recname_err = $recCreator_err = $recDiff_err = $recTime_err = "";

if($_SERVER["REQUEST_METHOD"] == "POST"){


    //Prepare search ONLY IF ALL CONDITIONS MET
//    $stcreate = $link->prepare("INSERT INTO recipe (`Ingredients`, `Instructions`, `Time`, `Difficulty`, `Name`, `Creator_ID`) VALUES (?,?,?,?,?,?)");
//
//    $stcreate->bind_param("ssiisi",  $recingreds, $recInstrucs, $recTime, $recDiff, $recname, $recCreator);
//
//    $stcreate->execute();


}

?>

<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        body{ font: 14px sans-serif; }
        .wrapper{ width: 360px; padding: 20px; }
    </style>
</head>
<body>

<!--Add forms for user input-->
    <div class="wrapper">
        <h2>Create Recipe</h2>
        <p>Please enter recipe information</p>
        <form action="<?php echo htmlspecialchars($_SERVER["PHP_SELF"]); ?>" method="post">
            <div class="form-group">
                <label>Recipe Name:</label>
                <input type="text" name="recipe" class="form-control <?php echo (!empty($recname_err)) ? 'is-invalid' : ''; ?>" value="<?php echo $recname; ?>">
                <span class="invalid-feedback"><?php echo $recname_err; ?></span>
            </div>

<!--            Reformat input to be done in a table with variable rows-->
            <div class="form-group">
                <label>Instructions</label>
                <input type="text" name="instructions" class="form-control <?php echo (!empty($recInstrucs_err)) ? 'is-invalid' : ''; ?>" value="<?php echo $recInstrucs; ?>">
                <span class="invalid-feedback"><?php echo $recInstrucs_err; ?></span>
            </div>
            <div class="form-group">
                <label>Ingredients</label>
                <input type="text" name="Ingredients" class="form-control <?php echo (!empty($recingreds_err)) ? 'is-invalid' : ''; ?>" value="<?php echo $recingreds; ?>">
                <span class="invalid-feedback"><?php echo $recingreds_err; ?></span>
            </div>


            <div class="form-group">
                <label>Time</label>
                <input type="number" id="quantity" name="quantity" min="1" max="5" class="form-control <?php echo (!empty($recTime_err)) ? 'is-invalid' : ''; ?>">
                <span class="invalid-feedback"><?php echo $recTime_err; ?></span>
            </div>
            <div class="form-group">
                <label>Difficulty</label>
                <input list="browsers" class="form-control <?php echo (!empty($recDiff_err)) ? 'is-invalid' : ''; ?>">
                <datalist id="browsers">
                    <option value=1>
                    <option value=2>
                    <option value=3>
                    <option value=4>
                    <option value=5>
                </datalist>
                <span class="invalid-feedback"><?php echo $recDiff_err; ?></span>
            </div>



            <div class="form-group">
                <input type="submit" class="btn btn-primary" value="Submit">
                <input type="reset" class="btn btn-secondary ml-2" value="Reset">
            </div>

        </form>

    </div>
</body>
</html>
