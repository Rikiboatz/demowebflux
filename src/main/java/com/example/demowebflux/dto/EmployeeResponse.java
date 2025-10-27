package com.example.demowebflux.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
	private String id;
	private String name;
	private String role;
	private double salary;
	private String status;
	private String createBy;
}
