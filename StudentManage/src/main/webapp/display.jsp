<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<%
	List<Student> rs= (List<Student>) request.getAttribute("list");
%>
<table border="1">

<tr>
<th>ID</th><th>Name</th><th>Edit</th><th>Delete</th>
</tr>

<%
	for(Student s:rs){
%>
<tr>
	<td><%=s.getId()%></td>
	<td><%=s.getName()%></td>
	<td><a href="Update?id=<%=s.getId()%>">Edit</a></td>
	<td><a href="Delete?id=<%=s.getId()%>">delete</a></td>
</tr>
<%} %>
</table>

</body>
</html>