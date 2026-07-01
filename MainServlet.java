package com.wipro.weather.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.eclipse.jdt.core.compiler.InvalidInputException;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Weather")
public class MainServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("operation");
		if(action.equals("newForecast")) {
			String result = addForecast(request);
			if(result.equals("FAIL") || result.equals("INVALID LOCATION") || result.equals("INVALID DATE") || result.equals("ALREADY EXISTS") ) {
				RequestDispatcher rd = request.getRequestDispatcher("error.html");
				rd.forward(request, response);
			}
			else {
				RequestDispatcher rd = request.getRequestDispatcher("success.html");
				rd.forward(request, response);
			}
		}
		
		else if(action.equals("viewForecast")) {
			WeatherBean weather = viewForecast(request);
			if(weather == null) {
				RequestDispatcher rd = request.getRequestDispatcher("displayForecast.jsp");
				rd.forward(request, response);
			}
			else {
				request.setAttribute("weather", weather);
				RequestDispatcher rd = request.getRequestDispatcher("displayForecast.jsp");
				rd.forward(request, response);
			}
		}
	}
	
	public String addForecast(HttpServletRequest request) {
		WeatherBean weather = new WeatherBean();
		String dateString = request.getParameter("date");
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date date = formatter.parse(dateString);
            weather.setDate(date);
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
		weather.setForecast(request.getParameter("forecast"));
		weather.setHumidity(Integer.parseInt(request.getParameter("humidity")));
		weather.setLocation(request.getParameter("location"));
		weather.setTemperature(Integer.parseInt(request.getParameter("temperature")));
		weather.setWind(request.getParameter("wind"));
		Administrator admin = new Administrator();
		String result = "";
		try {
			result  = admin.addForecast(weather);
		} catch (InvalidInputException e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public WeatherBean viewForecast(HttpServletRequest request) {
		Administrator admin = new Administrator();
		String dateString = request.getParameter("date");
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = formatter.parse(dateString);
        }
        catch(Exception e) {
        	e.printStackTrace();
        }
		return admin.viewForecast(request.getParameter("location"), date);
	}
}
