<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Expenses</title>
</head>
<body>
<h1>Add Expense</h1>
<form action="AddExpenseServlet" method="post">

Title :
<input type="text" name="title"><br><br>

Amount :
<input type="number" step="0.01" name="amount"><br><br>

Category :
<input type="text" name="category"><br><br>

Date :
<input type="date" name="date"><br><br>

<button type="submit">Add Expense</button>

</form>

<br>
<a href="Welcome.jsp">Back</a>

</body>
</html>