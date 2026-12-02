<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/addStudent"  method="post">


    <label>Name:</label>
	<input type="text" name="name" required>

	<label>Email:</label>
	<input type="email" name="email" required>

	<label>Course:</label>
	<input type="text" name="course" required>

	<label>Age:</label>
	<input type="number" name="age" required>
    

    <button type="submit">Register Student</button>

</form>
</body>
</html>