<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>

    <title>Registration Success</title>

    <style>

        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }

        .container {
            width: 400px;
            margin: 100px auto;
            background: white;
            padding: 30px;
            text-align: center;
            border-radius: 8px;
        }

        h2 {
            color: green;
        }

        a {
            display: block;
            margin: 20px;
            text-decoration: none;
            color: blue;
        }

    </style>

</head>

<body>

    <div class="container">

        <h2>
            <%= request.getAttribute("msg") %>
        </h2>

        <a href="register.html">
            Back to Registration
        </a>

        <a href="registration">
            View Registered Employees
        </a>

    </div>

</body>
</html>