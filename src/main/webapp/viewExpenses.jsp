<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*, Servlet.Expense"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Page</title>
</head>
<body>
<h2>Expense List</h2>
<%
ArrayList<Expense> list = (ArrayList<Expense>)request.getAttribute("expenses");

double total = 0;

if(list != null){
    for(Expense e : list){
        total += e.getAmount();
    }
}
%>

<h3>Total Expense: ₹ <%= total %></h3>
<table border="1">
<tr>
<th>Title</th>
<th>Amount</th>
<th>Category</th>
<th>Date</th>
<th>Action</th>
</tr>

<%
ArrayList<Expense> list = (ArrayList<Expense>)request.getAttribute("expenses");

if(list != null && list.size() > 0){
    for(Expense e : list){
%>

<tr>
<td><%= e.getTitle() %></td>
<td><%= e.getAmount() %></td>
<td><%= e.getCategory() %></td>
<td><%= e.getExpDate() %></td>
<td>
<a href="DeleteExpenseServlet?id=<%= e.getExId() %>">Delete</a>
</td>
</tr>

<%
    }
}else{
%>

<tr>
<td colspan="4">No expenses found</td>
</tr>

<%
}
%>

</table>
</body>
</html>