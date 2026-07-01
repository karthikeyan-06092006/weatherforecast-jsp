package com.wipro.weather.service;

import java.util.Date;

import org.eclipse.jdt.core.compiler.InvalidInputException;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;

public class Administrator {
	WeatherDAO dao = new WeatherDAO();
	public String addForecast(WeatherBean weatherBean) throws InvalidInputException {
		if(weatherBean==null || weatherBean.getDate() == null || weatherBean.getLocation()==null) {
			throw new InvalidInputException();
		}
		if(weatherBean.getLocation().length() < 2) {
			return "INVALID LOCATION";
		}
		if(weatherBean.getDate().before(new Date()) || weatherBean.getDate().equals(new Date())){
			return "INVALID DATE";
		}
		
		if(dao.reportExists(weatherBean.getLocation(), weatherBean.getDate())) {
			return "ALREADY EXISTS";
		}
		String id = dao.generateReportID(weatherBean.getLocation(),weatherBean.getDate());
		weatherBean.setReportId(id);
		return dao.createForecast(weatherBean);
	}
	
	public WeatherBean viewForecast(String location,Date date) {
		return dao.fetchForecast(location, date);
	}
}
