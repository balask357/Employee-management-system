package com.emp;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

	// save(Employee e)
	// findById(Integer id) -->primary key
	// findAll()
	// deleteById(Integer id)
	// save(Employee u) -->update

	public Employee findByName(String name);

}
