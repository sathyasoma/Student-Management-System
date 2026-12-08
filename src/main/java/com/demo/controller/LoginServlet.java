package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.StudentException;
import com.demo.model.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{

	private StudentService service;

	@Override
	public void init() {
		service = new StudentServiceImpl();
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {

			Student student = service.login(email, password);

			// Prevent session fixation
			HttpSession oldSession = request.getSession(false);

			if (oldSession != null) {
				oldSession.invalidate();
			}

			HttpSession session = request.getSession(true);

			session.setAttribute("studentId", student.getId());
			session.setAttribute("fullname", student.getFullname());
			session.setAttribute("email", student.getEmail());
			session.setAttribute("role", student.getRole());

			session.setMaxInactiveInterval(20 * 60);

			if ("ADMIN".equals(student.getRole())) {

				response.sendRedirect(request.getContextPath() + "/students/dashboard");

			} else {

				response.sendRedirect(request.getContextPath() + "/students/profile");
			}

		} catch (InvalidCredentialsException e) {

			request.setAttribute("error", "Invalid email or password.");

			request.getRequestDispatcher("/login.jsp").forward(request, response);

		} catch (StudentException e) {

			getServletContext().log("Login error", e);

			request.setAttribute("error", "Unable to login. Please try again.");

			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}
}
