package com.studentmanagementsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.studentmanagementsystem.dto.Student;
import com.studentmanagementsystem.service.StudentService;

@RestController
public class StudentController {

	// localhost:8080

	@Autowired
	StudentService studentService;

	@PostMapping("/add")
	public Student saveStudent(Student student) 
	{
		return studentService.saveStudent(student);

	}

	@DeleteMapping("/delete/{id}")
	public void deleteStudent(int id) 
	{
		studentService.deleteStudent(id);
	}

	@PostMapping("/update")
	public Student updateStudent(int oldStudentId, Student newStudent) 
	{
		newStudent.setId(oldStudentId);
		return studentService.saveStudent(newStudent);

	}

	@GetMapping("/viewStudents")
	private void viewStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            students.forEach(s -> System.out.printf("ID: %d | Name: %s | Marks: %.2f\n", s.getId(), s.getName(), s.getMarks()));
        }
    }



}
