package com.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButil {
	
	private static final String url="jdbc:mysql://localhost:3306/student";
	private static final String user="root";
	private static final String pwd="roots";

	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static Connection dbconnect() throws SQLException
	{
		return DriverManager.getConnection(url,user,pwd);
		
	}
	

}
