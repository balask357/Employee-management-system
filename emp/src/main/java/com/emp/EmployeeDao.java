package com.emp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {
	@Autowired
	EmployeeRepository repository;

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public Employee fetchById(int id) {
		Optional<Employee> o = repository.findById(id);
		if (o.isPresent()) {
			o.get();
		}
		return null;
	}

	public List<Employee> fetchAll() {
		return repository.findAll();
	}

	public String delete(int id) {
		repository.deleteById(id);
		return "data deleted...";
	}

	public Employee updateEmployee(Employee employee) {
		return repository.save(employee);
	}

}
