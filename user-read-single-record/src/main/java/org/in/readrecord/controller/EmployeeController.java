package org.in.readrecord.controller;

import org.in.readrecord.dto.EmployeeDto;
import org.in.readrecord.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@GetMapping("/getemployee/{id}")
	public ResponseEntity<EmployeeDto> get(@PathVariable int id){
		EmployeeDto get=service.get(id);
		return ResponseEntity.status(HttpStatus.OK).body(get);
	}
}
