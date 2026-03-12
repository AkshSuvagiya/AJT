
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
</head>
<body>
<% HttpSession hs2=request.getSession(); 
	String username1=(String)hs2.getAttribute("username");
%>
<h1>Welcome Back.. <%= username1 %></h1>
<a href="addExpense.jsp">Add Expense</a><br><br>

<a href="ViewExpenseServlet">View Expenses</a><br><br>

<a href="Logout.jsp">Logout</a>
<p>You can <a href="Logout.jsp">Logout</a> from here</p>
</body>
</html>