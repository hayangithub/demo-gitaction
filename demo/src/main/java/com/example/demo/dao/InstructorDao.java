package com.example.demo.dao;

import com.example.demo.entities.Instructor;

public interface InstructorDao {
	
	public void save(Instructor instructor);
	public Instructor findInstructorById(int id);

}
