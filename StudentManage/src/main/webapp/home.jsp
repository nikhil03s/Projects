<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%

	String user= (String) session.getAttribute("user");

%>
<h1>Hello <%= user %></h1>

<a href="ViewServlet">Click here to fetch all student</a>

</body>
</html>