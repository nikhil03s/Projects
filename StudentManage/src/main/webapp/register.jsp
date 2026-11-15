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
		String err= (String) request.getAttribute("error");
	
		if(err!=null){
	%>
	  <p><%=err %></p>
	
	<% 
			
		}
	%>
	<h2>Register Student</h2>
	<form action="RegisterServlate" method="post">
	name:<input type="text" name="name">
	<input type="submit" name="Submit">
	</form>
</body>
</html>