package com.personal.department.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.personal.department.dto.DepartmentDto;
import com.personal.department.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;

	@PostMapping("/addDepartment")
	public ResponseEntity<DepartmentDto> saveDepartment(@RequestBody DepartmentDto departmentDto){
		DepartmentDto dto=this.departmentService.saveDepartment(departmentDto);
		return ResponseEntity.ok(dto);
	}
	
	@GetMapping("/getDepartment")
	public ResponseEntity<DepartmentDto> getDepartment(@RequestParam String departmentCodde){
		DepartmentDto dto=this.departmentService.getDepartmentByCode(departmentCodde);
		return ResponseEntity.ok(dto);
	}
	
}
