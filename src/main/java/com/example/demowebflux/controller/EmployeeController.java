package com.example.demowebflux.controller;

import com.example.demowebflux.dto.EmployeeRequest;
import com.example.demowebflux.dto.EmployeeResponse;
import com.example.demowebflux.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	
	@PostMapping("/created")
	public Mono<EmployeeResponse> createEmployee(@RequestBody EmployeeRequest request, @RequestHeader("X-User") String user) {
		return employeeService.createEmployee(request, user);
	}
	
	
	@GetMapping("/get/{id}")
	public Mono<EmployeeResponse> getEmployeeById(@PathVariable("id") String id) {
		return employeeService.getById(id);
	}
	
	
	@GetMapping("/get/all")
	public Flux<EmployeeResponse> getAllEmployee() {
		return null;
	}
	
	
	@PutMapping("/update/{id}")
	public Mono<EmployeeResponse> updateEmployee(@PathVariable("id") String id, @RequestBody EmployeeRequest request, 
			@RequestHeader("X-User") String user) {
		return employeeService.updateEmployee(id, request, user);
	}
	
	
	@DeleteMapping("/delete/{id}")
	public Mono<Void> deleteEmployee(@PathVariable("id") String id, @RequestHeader("X-User") String user) {
		return employeeService.deleteEmployee(id, user);
	}
}
