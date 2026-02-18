package com.klu.demo.service.impl;
import java.util.List;
import java.awt.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.klu.demo.model.Student;
import com.klu.demo.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	private List<Student> studentList=new ArrayList()<>();
	
	@Override
	public String getWelcomeMessage() {
	return "Welcome to the jujutsu High from Tokyo";
	}
	
	@Override
	public Student createStudent(Student student) {
		studentList.add(student);
		return student;
	}
	
	@Override
	public Student getStudentById(int id) {
		for(Student s: studentList) {
			
			if((s.getId)==id) {
				return s;
			}
		}
		return null;
	}
	
	@Override
	public List<Student> getAllStudents(){
		return studentList;
	}
	
	@Override
	public Student updateStudent(int id,Student student) {
		for(int i=0;i<studentList.size();i++) {
			if (studentList.get(i).getId()==id) {
				student.setId(id);
				studentList.set(i, student);
				return student;
			}
		}
		return null;
	}
	
	@Override
	public String deleteStudent(int id) {
		for(Student s:studentList) {
			if(s.getId()==id) {
				studentList.remove(s);
				return "Student record deleted";
			}
		}
		return "no student record found";
	}
	
	@Override
	public List<Student> searchStudents-(String name, String course){
		List<Student> result = new ArrayList<>
		
		for(Student s: studentList) {
			if(s.getName().equalsIgnoreCase(name)
					&& s.getcourse()==course) {
				result.add(s);
			}
		}
		return result;
	}
	
	
}	
