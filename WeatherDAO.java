package com.wipro.weather.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	private Connection con;

	public String createForecast(WeatherBean weatherBean) {
		con = DBUtil.getDBConnection();
		int res;
		try {
			PreparedStatement ps = con.prepareStatement("INSERT INTO WEATHER_TB VALUES(?,?,?,?,?,?,?)");
			ps.setString(1, weatherBean.getReportId());
			ps.setString(2, weatherBean.getLocation());
			ps.setDate(3, new java.sql.Date(weatherBean.getDate().getTime()));
			ps.setInt(4, weatherBean.getTemperature());
			ps.setInt(5, weatherBean.getHumidity());
			ps.setString(6, weatherBean.getWind());
			ps.setString(7, weatherBean.getForecast());
			res = ps.executeUpdate();
			if (res > 0) {
				return weatherBean.getReportId();
			}
			return "FAIL";

		} catch (SQLException e) {
			e.printStackTrace();
			return "FAIL";
		}

	}

	public WeatherBean fetchForecast(String location, Date date) {
		con = DBUtil.getDBConnection();
		WeatherBean weather = null;
		try {
			PreparedStatement ps = con.prepareStatement("SELECT * FROM WEATHER_TB WHERE LOCATION = ? AND R_DATE = ?");
			ps.setString(1, location);
			ps.setDate(2, new java.sql.Date(date.getTime()));
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				weather = new WeatherBean();
				weather.setReportId(rs.getString(1));
				weather.setLocation(rs.getString(2));
				weather.setDate(rs.getDate(3));
				weather.setTemperature(rs.getInt(4));
				weather.setHumidity(rs.getInt(5));
				weather.setWind(rs.getString(6));
				weather.setForecast(rs.getString(7));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return weather;
	}

	public String generateReportID(String location,Date date) {
		con = DBUtil.getDBConnection();
		try{
			DateFormat format = new SimpleDateFormat("yyyMMdd");
			String temp = format.format(date);
			temp+=location.substring(0,2).toUpperCase();
			int num=0;
			PreparedStatement ps = con.prepareStatement("SELECT WEATHER_SEQ.NEXTVAL FROM DUAL");
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				num = rs.getInt(1);
			}
			temp+=num;
			return temp;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean reportExists(String location,Date date) {
		return fetchForecast(location,date)==null?false:true;
	}
}
