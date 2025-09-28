package com.studentmanagementsystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.studentmanagementsystem.dao.StudentDao;
import com.studentmanagementsystem.dto.Student;
import com.studentmanagementsystem.repo.StudentRepo;

public class StudentService {
	@Autowired
	StudentDao studentDao;

	public Student saveStudent(Student student) 
	{
		return studentDao.saveStudent(student);

	}

	public void deleteStudent(int id) 
	{
		studentDao.deleteStudent(id);
	}
	

	public Student updateStudent(int oldStudentId,Student newStudent) 
	{
		newStudent.setId(oldStudentId);
		return studentDao.saveStudent(newStudent);
		
	}

	public List<Student> getAllStudents() {
		
		return studentDao.getAllStudents();
	}
}
