<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.weather.bean.WeatherBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% WeatherBean weather = (WeatherBean)request.getAttribute("weather"); 
if(weather == null){
	out.print("No matching records exixts! Please try again!");
}
else{
%>
<table border=1>
		<tr>
			<th>Report Id</th>
			<th>Location</th>
			<th>Date</th>
			<th>Humidity</th>
			<th>Temperature</th>
			<th>Forecast</th>
			<th>Wind</th>
		</tr>
		<tr>
			<td><%= weather.getReportId() %></td>
			<td><%= weather.getLocation() %></td>
			<td><%= weather.getDate() %></td>
			<td><%= weather.getHumidity() %></td>
			<td><%= weather.getTemperature() %></td>
			<td><%= weather.getForecast() %></td>
			<td><%= weather.getWind() %></td>
			
		</tr>
	</table>
	<%
	}
%>
</body>
</html>