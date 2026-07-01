package com.wipro.weather.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	private static Connection con;
	
	public static Connection getDBConnection() {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system","admin");
			return con;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
