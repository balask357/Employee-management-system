package com.emp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeService service;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Employee>> saveEmployee(@RequestBody Employee e) {
		return service.saveEmployee(e);
	}

	@GetMapping("/get")
	public ResponseEntity<ResponseStructure<Employee>> fetchById(@RequestParam int id) {
		return service.fetchById(id);
	}

	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<List<Employee>>> fetchAll() {
		return service.fetchAll();
	}

	@DeleteMapping("/delete/{id}")
	public void delete(@PathVariable int id) {
		service.delete(id);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<Employee>> UpdateEmployee(@PathVariable int id, @RequestBody Employee e) {
		return service.UpdateEmployee(id, e);
	}

	@PutMapping("/updatePhone/{id}/{phone}")
	public ResponseEntity<ResponseStructure<Employee>> UpdateEmployeePhone(@PathVariable int id,
			@PathVariable long phone) {
		return service.UpdateEmployeePhone(id, phone);
	}
}
