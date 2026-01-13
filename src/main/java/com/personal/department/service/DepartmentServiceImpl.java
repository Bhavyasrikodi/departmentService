package com.personal.department.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.personal.department.dto.DepartmentDto;
import com.personal.department.entity.Department;
import com.personal.department.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService{

	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
		Department dept=this.modelMapper.map(departmentDto,Department.class);
		Department savedDept=departmentRepository.save(dept);
		DepartmentDto dto=this.modelMapper.map(savedDept,DepartmentDto.class);
		return dto;
	}

	@Override
	public DepartmentDto getDepartmentByCode(String departmentCodde) {
		Department dept=this.departmentRepository.findByDepartmentCodde(departmentCodde);
		DepartmentDto dto=this.modelMapper.map(dept,DepartmentDto.class);
		return dto;
	}
	
	

}
