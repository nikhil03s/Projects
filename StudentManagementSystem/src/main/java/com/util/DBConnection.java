package com.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver Loaded");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static Connection dbConnection() throws SQLException
	{
		String url="jdbc:mysql://localhost:3306/student_management_system";
		String user="root";
		String pwd="roots";
		System.out.println("Connection created");
		return DriverManager.getConnection(url,user,pwd);
	}
	
	public static void close(Connection connection, Statement statement) throws SQLException {
		if(connection!=null)
			connection.close();
		if(statement!=null)
			statement.close();
			
	}

}
