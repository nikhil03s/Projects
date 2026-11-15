package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.Student;
import com.util.DButil;

public class UpdateStudent {
	int row;
	public Student updatestud(int id)
	{
		Student student=null;
		String sql="Update stude_info set name=? where id ="+id;
		try(Connection connection=DButil.dbconnect();
			PreparedStatement pstm=connection.prepareStatement(sql);
			ResultSet rs= pstm.executeQuery())
		{
			if(rs.next())
			{
				student=new Student();
				student.setId(rs.getInt("id"));
				student.setName(rs.getString("name"));
			}
			
		}catch (Exception e) {
			// TODO: handle exception
		}
		return student;
		
	}

}
