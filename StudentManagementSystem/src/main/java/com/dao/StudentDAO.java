package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.util.DBConnection;

public class StudentDAO {
	
	int row;
	Connection connection;
	public void addStudent(Student student)
	{
		try {
			connection= DBConnection.dbConnection();
			String sql="insert into student (name,email,course,age) values (?,?,?,?)";
			PreparedStatement pstm =connection.prepareStatement(sql);
			pstm.setString(1, student.getName());
			pstm.setString(2, student.getEmail());
			pstm.setString(3, student.getCourse());
			pstm.setInt(4, student.getAge());

			
			row =pstm.executeUpdate();
			System.out.println("Inserted");
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	public List<Student> getAllStudent() {
		// TODO Auto-generated method stub
		 List<Student> sList=new ArrayList<Student>();
		 PreparedStatement preparedStatement=null;
		try {
			String sql="select * from student";
			preparedStatement =connection.prepareStatement(sql);
		    ResultSet resultSet=preparedStatement.executeQuery();
		    while(resultSet.next())
		    {
		        int id = resultSet.getInt("id");
		        String name = resultSet.getString("name");
		        String email = resultSet.getString("email");
		        String course = resultSet.getString("course");
		        int age = resultSet.getInt("age");
		        
		        Student student=new Student();
		        student.setId(id);
		        student.setName(name);
		        student.setEmail(email);
		        student.setCourse(course);
		        student.setAge(age);
		        
		        sList.add(student);
		        
		    }
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			DBConnection.close(connection, preparedStatement);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sList;


		
	}

}
