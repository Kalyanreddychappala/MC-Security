package org.in.deleterecord.controller;

import org.in.deleterecord.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired	
	private EmployeeService service;
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<Object> delete(@PathVariable int id){
		service.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Employee Deleted successfully");
	}
}
