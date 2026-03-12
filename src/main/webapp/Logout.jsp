<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Logout Page</title>
</head>
<body>
<% 
	HttpSession hs3=request.getSession();
	if(hs3!=null)
		hs3.invalidate();
	
	response.sendRedirect("index.html");
%>>
</body>
</html>