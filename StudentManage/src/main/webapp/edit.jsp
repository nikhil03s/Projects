<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@page import="com.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%

 Student s= (Student) request.getAttribute("data");
%>
<form action="UpdateServlet" method="post">
<input type="hidden" name="id" value="<%=s.getId() %>">
Name:<input type="text" name="name" value="<%=s.getName() %>">
<input type="submit">
</form>

</body>
</html>