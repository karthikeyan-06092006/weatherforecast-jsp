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
<input type="hidden" name="operation" value="newForecast">
Location : <input type="text" name="location"><br>
Date : <input type="date" name="date"><br>
Humidity : <input type="text" name="humidity"><br>
Temperature :<input type="text" name="temperature"><br>
Wind :<input type="text" name="wind"><br>
Forecast :<input type="text" name="forecast"><br>
<button type="submit">Add</button>
</form>
</body>
</html>