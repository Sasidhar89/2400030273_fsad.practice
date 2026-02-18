package com.klu.demo.service;
import java.awt.List;
import java.util.List;

import com.klu.demo.model.Student;

public interface StudentService {

		String getWelcomeMessage();
		Student createStudent(Student student);
		Student getStudentById(int id);
		List<Student> getAllStudents();
		Student updateStudenty(int id, Student student);
		String deleteStudent(int id);
		List<Student> searchStudent(String name);
	}
}
