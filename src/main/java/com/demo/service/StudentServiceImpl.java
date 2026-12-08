package com.demo.service;

import java.sql.SQLException;
import java.util.List;

import com.demo.dao.StudentDao;
import com.demo.dao.StudentDaoImpl;
import com.demo.exceptions.DuplicateEmailException;
import com.demo.exceptions.InvalidCredentialsException;
import com.demo.exceptions.StudentException;
import com.demo.exceptions.StudentNotFoundException;
import com.demo.model.Student;

public class StudentServiceImpl implements StudentService {

	// create dao layer object to transafer from service to dao

	StudentDao dao = new StudentDaoImpl();

	@Override
	public void register(Student s) throws DuplicateEmailException, StudentException {

		try {
			validate(s, true);
			if (dao.findByEmail(s.getEmail()) != null) {
				throw new DuplicateEmailException("Email is alredy registered..");
			}
			s.setPassword(s.getPassword());
			dao.register(s);
		} catch (StudentException e) {
			throw e;
		} catch (Exception e) {
			if (isDuplicateKey(e)) {
				throw new DuplicateEmailException("Email is alredy registeres");
			}
			throw new StudentException("Rgeistration failed ", e);
		}
	}

	@Override
	public Student login(String email, String password) throws InvalidCredentialsException, StudentException {

		try {
			if (email == null || password == null || email.isBlank() || password.isBlank()) {

				throw new InvalidCredentialsException("Please enter email and password.");
			}

			Student s = dao.findByEmail(email.trim());
			return s;

		} catch (StudentException e) {

			throw e;

		} catch (Exception e) {

			throw new StudentException("Login failed. Please try again.", e);
		}
	}

	
	@Override
	public List<Student> getAllStudents() throws StudentException {
		try {
			return dao.getAllStudents();
		} catch (Exception e) {
			throw new StudentException("Unable to fetch students.", e);
		}
	}

	@Override
	public Student getStudentById(int id) throws StudentNotFoundException, StudentException {
		try {

			Student s = dao.getStudentById(id);

			if (s == null) {
				throw new StudentNotFoundException("Student record not found.");
			}

			return s;

		} catch (StudentException  e) {
			throw e;
		} catch (Exception e) {
			throw new StudentException("Unable to fetch student.", e);
		}
	}

	@Override
	public void updateStudent(Student s) throws StudentNotFoundException, StudentException {
		try {

			validate(s, false);

			if (dao.isEmailExists(s.getEmail(), s.getId())) {
				throw new DuplicateEmailException("This email belongs to another student.");
			}

			if (!dao.updateStudent(s)) {
				throw new StudentNotFoundException("Student record not found.");
			}

		} catch (StudentException e) {
			throw e;
		} catch (Exception e) {

			throw new StudentException("Update failed.", e);
		}
	}

	@Override
	public void deleteStudent(int id) throws StudentNotFoundException, StudentException {

		try {

			if (!dao.deleteStudent(id)) {
				throw new StudentNotFoundException("Student record not found.");
			}

		} catch (StudentException e) {
			throw e;
		} catch (Exception e) {
			throw new StudentException("Delete failed.", e);
		}
	}

	@Override
	public int getTotalStudents() throws StudentException {
		try {
			return dao.getTotalStudents();
		} catch (Exception e) {
			throw new StudentException("Unable to fetch dashboard statistics.", e);
		}
	}
	// validate the student data //Sathya_191916@gmail.com
		private void validate(Student s, boolean register) throws StudentException {
			if (s.getFullname() == null || s.getFullname().trim().length() < 3) {
				throw new StudentException("full name should be greter 3 charecter");
			}
			if (s.getEmail() == null || !s.getEmail().trim().matches("^[A-Za-z0-9+._-]+@[A-Za-z0-9.-]+$")) {
				throw new StudentException("Emailmust be satisfied given regex");
			}
			if (register && (s.getPassword() == null || s.getPassword().length() < 8)) {
				throw new StudentException("Password must be minimum 8 characters");
			}
			if (s.getContact() != null && !s.getContact().isBlank() && !s.getContact().matches("[6-9][0-9]{9}")) {
				throw new StudentException("contact number must be valid..");
			}
		}

		// check duplicate key(primary key voilation exception )
		public boolean isDuplicateKey(Exception e) {
			Throwable current = e;

			while (current != null) {
				if (current instanceof SQLException) {
					SQLException sql = (SQLException) current;

					if ("23000".equals(sql.getSQLState())) {
						return true;
					}
				}
				current = current.getCause();
			}
			return false;
		}


}
