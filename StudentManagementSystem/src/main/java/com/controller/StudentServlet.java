package com.controller;

import java.io.IOException;
import java.util.List;

import com.dao.StudentDAO;
import com.model.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addStudent")
public class StudentServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name= req.getParameter("name");
		String email= req.getParameter("email");
		String course = req.getParameter("course");
		String age= req.getParameter("age");
		int sage=Integer.parseInt(age);
		
		Student student=new Student();
		student.setName(name);
		student.setEmail(email);
		student.setCourse(course);
		student.setAge(sage);
		
		StudentDAO studentDAO=new StudentDAO();
		studentDAO.addStudent(student);
		
		List<Student> studs =studentDAO.getAllStudent();
		System.out.println(studs.toString());
		
//		RequestDispatcher rsDispatcher =req.getRequestDispatcher("student.jsp");
//		rsDispatcher.forward(req, resp);
//		rsDispatcher.include(req, resp);
	}

}
