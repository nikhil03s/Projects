package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.util.DButil;

public class FetchStudent {
	
	
	public List<Student> allstudent()
	{
		List<Student> slist= new ArrayList<Student>();
		String sql="select * from stude_info";
		try(Connection connection=DButil.dbconnect();
				PreparedStatement pStatement=connection.prepareStatement(sql);
				ResultSet rSet= pStatement.executeQuery(); ) {
			while(rSet.next())
			{
				int id=rSet.getInt("id");
				String name= rSet.getString("name");
				Student student=new Student();
				student.setId(id);
				student.setName(name);
				slist.add(student);
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		return slist;
	}

}
