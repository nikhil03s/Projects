package com.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.model.Student;
import com.util.DButil;

public class EditStudeDao {
	public static Student editRow(int id)
	{
		Student s=null;
		try(Connection connection=DButil.dbconnect();
			Statement stm= connection.createStatement())
		{
			ResultSet rs=stm.executeQuery("select * from stude_info where id="+id);
			if(rs.next())
			{
				s= new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				
			}
		}catch (Exception e) {
			// TODO: handle exception
		}
		return s;
	}
}
