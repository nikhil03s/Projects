package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.model.Student;
import com.util.DButil;

public class StudenDAO {
	int row;
	public int addStudent(Student student)
	{
		String sql="insert into stude_info (name) values (?)";
		try(Connection connection= DButil.dbconnect();PreparedStatement pstm= connection.prepareStatement(sql)) {
			pstm.setString(1,student.getName());
			row=pstm.executeUpdate();	
		} catch (Exception e) {
			// TODO: handle exception
		}
		return row;
	}
}
