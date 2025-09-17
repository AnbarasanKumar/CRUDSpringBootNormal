 package com.example.demo.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Servies.Servies;
import com.example.demo.model.Students;

@RestController
public class Controller {

	@Autowired
	private Servies servies;
	
	@PostMapping("/create")
	public Students CreateStudent(@RequestBody Students students) {
		return servies.SaveUser(students);
		
	}
	
	@GetMapping("/getStudent")
	public List<Students> ShowTheStudents(){
		return servies.getAllStudents();
		
	}
	
	@GetMapping("/getStudent/{id}")
	public Optional<Students> getStudentById(@PathVariable int id){
		return servies.getStudentById(id);
		
	}
	
	@PutMapping("/update")
	public String UpdateStudent(@RequestBody Students students) {
 		return servies.UpdateStudents(students);
	}
	
	@DeleteMapping("/delete")
	public String delete() {
		return servies.deleteStudent();
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteById(@PathVariable int id){
		return servies.deleteStudentById(id);
		
	}
	
	
	
	
}
