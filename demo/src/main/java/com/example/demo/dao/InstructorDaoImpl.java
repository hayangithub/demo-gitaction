package com.example.demo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entities.Instructor;
import jakarta.persistence.EntityManager;

@Repository
public class InstructorDaoImpl implements InstructorDao {

	private EntityManager em;
	
	@Autowired
	public InstructorDaoImpl (EntityManager em) {
		this.em=em;
	}
	
	@Override
	@Transactional
	public void save(Instructor instructor) {
		em.persist(instructor);
		
	}

	@Override
	public Instructor findInstructorById(int id) {
		Instructor instructor = em.find(Instructor.class, id);
		return instructor;
	}

}
