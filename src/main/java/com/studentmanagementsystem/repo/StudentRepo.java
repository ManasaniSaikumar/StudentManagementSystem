package com.studentmanagementsystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentmanagementsystem.dto.Student;

public interface StudentRepo extends JpaRepository<Student, Integer>
{
	 

	   
}
