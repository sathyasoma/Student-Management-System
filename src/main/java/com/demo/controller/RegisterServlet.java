package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.StudentException;
import com.demo.model.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet{

	StudentService service;
	@Override
	public void init() {
		service=new StudentServiceImpl();
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		res.setCharacterEncoding("UTF-8");
		String fullname=req.getParameter("fullname");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String contact=req.getParameter("contact");
		
		Student s= new Student(fullname, email, password, contact);
		try {
			service.register(s);
			res.sendRedirect(req.getContextPath()+"/login.jsp?registered=1");
		} catch (DuplicateEmailException e) {
			req.setAttribute("erroe", "this email alresy registered");
			req.getRequestDispatcher("/register.jsp").forward(req, res);
			
		} catch (StudentException e) {
			getServletContext().log("Registraion failed...",e);
			req.setAttribute("error", e.getMessage());
			req.getRequestDispatcher("/register.jsp").forward(req, res);
		}
		
		
		
		
		
		
		
		
	}
}
