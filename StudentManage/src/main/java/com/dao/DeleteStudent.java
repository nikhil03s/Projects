package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

import com.model.Student;
import com.util.DButil;

public class DeleteStudent {
	
	public void deleteStud(int id)
	{
		try(Connection connection=DButil.dbconnect();
				Statement stm=connection.createStatement())
			{
				stm.executeUpdate("DELETE FROM stude_info WHERE id ="+id);
			}catch (Exception e) {
				// TODO: handle exception
			}
		
	}

}
