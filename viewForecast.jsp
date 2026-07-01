<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="Weather" method="post">
<h1>View</h1>
<input type="hidden" name="operation" value="viewForecast">
Date : <input type="date" name="date"><br>
Location : <input type="text" name="location"><br>
<button type="submit">View</button>
</form>
</body>
</html>