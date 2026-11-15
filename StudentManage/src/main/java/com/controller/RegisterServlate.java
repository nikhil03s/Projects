package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.dao.FetchStudent;
import com.dao.StudenDAO;
import com.model.Student;
import com.mysql.cj.Session;

/**
 * Servlet implementation class RegisterServlate
 */
@WebServlet("/RegisterServlate")
public class RegisterServlate extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlate() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		FetchStudent fetchStudent= new FetchStudent();
		request.setAttribute("list"	, fetchStudent.allstudent());
		request.getRequestDispatcher("display.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	String name= request.getParameter("name");
		
		if(name.isEmpty())
		{
			request.setAttribute("error", "Name need to filled");
			request.getRequestDispatcher("register.jsp").forward(request, response);
			return;
		}
		
		Student student=new Student();
		student.setName(name);
		
		StudenDAO studenDAO=new StudenDAO();
		int row=studenDAO.addStudent(student);
		System.out.println("inster row"+1);
		
		HttpSession session= request.getSession();
		session.setAttribute("user", name);
		
		Cookie cookie= new Cookie("username", name);
		response.addCookie(cookie);
		
		response.sendRedirect("home.jsp");
		
	}

}
