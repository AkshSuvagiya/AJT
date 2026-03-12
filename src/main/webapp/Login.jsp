<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>
<body>
<h1>Login Page</h1>
<form action="Login" method="post">
Username: <input type="text" name="Username" required><br><br>
Password: <input type="text" name="Password" required><br><br>
Email: <input type="text" name="Email" ><br><br>
<button type="submit">Login</button>
</form>
<p><a href="index.html">Back to home page</a></p>
<%String error=request.getParameter("error");
if(error!=null && error.equals("1")){
%>
<p style="color: red;">Invalid Username Or Password ... Try Again
<%}%>
<%String result=request.getParameter("result");
if(result!=null && result.equals("success")){
%>
<p style="color: green;">Registration successfully completed !
<%}%>
</body>
</html>