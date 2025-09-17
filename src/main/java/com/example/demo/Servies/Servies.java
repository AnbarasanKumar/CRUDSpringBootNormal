package com.example.demo.Servies;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demo.Repository.StudentRepo;
import com.example.demo.model.Students;

@Service
public class Servies {
	
	
	@Autowired 
	private StudentRepo repo;
	
	public Students SaveUser(Students student)
	{
		return repo.save(student);
		
	}
	
	public List<Students> getAllStudents(){
		return repo.findAll();
		
	}
	
	public Optional<Students> getStudentById(int id) {
		return repo.findById(id);
		
	}
	
	public String UpdateStudents(Students students) {
		 repo.save(students);
		 return "Update";
		
	}
	
	public String deleteStudentById(int id) {
		repo.deleteById(id);
		return "Delete";
		 
	}
	
	public String deleteStudent() {
		repo.deleteAll();
		return "Delete All";
		
	}
	

}
