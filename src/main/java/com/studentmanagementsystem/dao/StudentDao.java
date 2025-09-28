package com.studentmanagementsystem.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.studentmanagementsystem.dto.Student;
import com.studentmanagementsystem.repo.StudentRepo;

public class StudentDao{
	@Autowired
	StudentRepo studentRepo;
	
	private final List<Student> student= new ArrayList<>();
	
	public Student saveStudent(Student student)
	{
		return studentRepo.save(student);
		
	}

    public void deleteStudent(int id) 
    {
    	studentRepo.deleteById(id);
    }
    
   
    public Student updateStudent(int oldStudentId,Student newStudent) 
	{
		newStudent.setId(oldStudentId);
		return studentRepo.save(newStudent);
		
	}

	public List<Student> getAllStudents() {
		
		return studentRepo.findAll();
	}
}
