package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

import com.model.Student;
import com.util.DButil;

public class UpdateDao {
	public static void updateStud(Student student)
	{
		
		try(Connection connection=DButil.dbconnect();
				Statement stm= connection.createStatement()) {
			String q="Update stude_info set"
					+"name="+student.getName() +","
					+"where id="+student.getId();
			stm.execute(q);
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

}
