package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.InstructorDao;
import com.example.demo.entities.Instructor;
import com.example.demo.entities.InstructorDetails;

@RestController
public class InstructorController {
	
	private InstructorDao instructorDao;
	
	@Autowired
	public InstructorController(InstructorDao instructorDao) {
		this.instructorDao =instructorDao;
	}
	
	@PostMapping("/save")
	public ResponseEntity<String> saveInstructor(@RequestBody Instructor instructor) {
		//Instructor instructor = new Instructor("Chad", "Barby" , "chad@gmail");
		//InstructorDetails insDetails = new InstructorDetails("youtube.com", "coding");
		//instructor.setInstructorDetails(insDetails);	
		instructorDao.save(instructor);
		return ResponseEntity.ok("Instructor created successfully");
	}
	
	@GetMapping("/instructor/{id}")
	public ResponseEntity<Instructor> getInstructor(@PathVariable int id){
		Instructor instructor=instructorDao.findInstructorById(id);
		if(instructor == null) {
			return ResponseEntity.notFound().build();
			//return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return ResponseEntity.ok(instructor);
	}

}
