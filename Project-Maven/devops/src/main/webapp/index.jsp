<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>DevOps Web App</title>
</head>
<body>
    <h2>Welcome to my DevOps Web Application!</h2>
    
    <!-- This form sends data to our HelloServlet backend -->
    <form action="hello" method="GET">
        <label for="username">Enter your name:</label>
        <input type="text" id="username" name="name" required>
        <button type="submit">Say Hello</button>
    </form>
</body>
</html>

