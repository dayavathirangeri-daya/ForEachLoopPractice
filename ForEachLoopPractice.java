<!DOCTYPE html>
<html>
<head>
    <title>ForEach Loop Practice</title>
    <style>
        body {
            font-family: Arial;
            text-align: center;
            margin-top: 50px;
        }
        h1 {
            color: blue;
        }
        .box {
            background-color: #f2f2f2;
            padding: 15px;
            width: 300px;
            margin: 10px auto;
            border-radius: 8px;
        }
    </style>
</head>
<body>

    <h1>ForEach Loop Practice</h1>
    <div id="output"></div>

    <script>
        // Array of students
        let students = ["Akhila", "Ravi", "Sita", "Rahul", "Priya"];

        let outputDiv = document.getElementById("output");

        // Using forEach loop
        students.forEach(function(student, index) {
            let newDiv = document.createElement("div");
            newDiv.className = "box";
            newDiv.innerHTML = "Student " + (index + 1) + ": " + student;
            outputDiv.appendChild(newDiv);
        });
    </script>

</body>
</html>