package com.emp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.emp.*;

import ch.qos.logback.core.model.conditional.ElseModel;


@Service
public class EmployeeService {
	@Autowired
	EmployeeDao dao;

	public ResponseEntity<ResponseStructure<Employee>> saveEmployee(Employee e) {
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setStatus(HttpStatus.CREATED.value());
		rs.setMessage("data saved successfully....");
		rs.setData(dao.saveEmployee(e));
		ResponseEntity<ResponseStructure<Employee>> entity = new ResponseEntity<ResponseStructure<Employee>>(rs,
				HttpStatus.CREATED);
		return entity;
	}

	public ResponseEntity<ResponseStructure<Employee>> fetchById(int id) {
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setStatus(HttpStatus.OK.value());
		rs.setMessage("data fetched....");
		rs.setData(dao.fetchById(id));
		ResponseEntity<ResponseStructure<Employee>> entity = new ResponseEntity<ResponseStructure<Employee>>(rs,
				HttpStatus.OK);
		return entity;
	}

	public ResponseEntity<ResponseStructure<List<Employee>>> fetchAll() {
		ResponseStructure<List<Employee>> rs = new ResponseStructure<>();
		rs.setStatus(HttpStatus.OK.value());
		rs.setMessage("all data fetched....");
		rs.setData(dao.fetchAll());
		ResponseEntity<ResponseStructure<List<Employee>>> entity = new ResponseEntity<ResponseStructure<List<Employee>>>(
				rs, HttpStatus.OK);
		return entity;
	}

	public ResponseEntity<ResponseStructure<String>> delete(int id) {
		Employee e = dao.fetchById(id);
		if (e != null) {
			ResponseStructure<String> rs = new ResponseStructure<>();
			rs.setStatus(HttpStatus.OK.value());
			rs.setMessage("data deleted successfully");
			rs.setData(dao.delete(id));

			ResponseEntity<ResponseStructure<String>> entity = new ResponseEntity<ResponseStructure<String>>(rs,
					HttpStatus.OK);

			return entity;
		} else
			return null;
	}

	public ResponseEntity<ResponseStructure<Employee>> UpdateEmployee(int id, Employee UpdateEmployee) {
		ResponseEntity<ResponseStructure<Employee>> oldemployee = fetchById(id);
		if (oldemployee != null) {
			ResponseStructure<Employee> rs = new ResponseStructure<>();
			rs.setStatus(HttpStatus.OK.value());
			rs.setMessage("data updated successfully");
			rs.setData(dao.updateEmployee(UpdateEmployee));
			UpdateEmployee.setId(id);

			ResponseEntity<ResponseStructure<Employee>> entity = new ResponseEntity<ResponseStructure<Employee>>(rs,
					HttpStatus.OK);

			return entity;
		} else {
			return null;
		}
	}

	public ResponseEntity<ResponseStructure<Employee>> UpdateEmployeePhone(int id, long phone) {
		Employee employee = dao.fetchById(id);
		if (employee != null) {
			employee.setPhone(phone);
			ResponseStructure<Employee> rs = new ResponseStructure<>();
			rs.setStatus(HttpStatus.OK.value());
			rs.setMessage("data updated successfully");
			rs.setData(dao.updateEmployee(employee));

			ResponseEntity<ResponseStructure<Employee>> entity = new ResponseEntity<ResponseStructure<Employee>>(rs,
					HttpStatus.OK);

			return entity;
		}
		return null;
	}
}
