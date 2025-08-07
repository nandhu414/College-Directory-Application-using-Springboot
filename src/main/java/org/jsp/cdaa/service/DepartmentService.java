package org.jsp.cdaa.service;

import org.jsp.cdaa.entity.Department;

import org.springframework.http.ResponseEntity;


public interface DepartmentService {

	ResponseEntity<?> saveDepartment(Department department);

	ResponseEntity<?> findAllDepartment();

	ResponseEntity<?> findDepartmentById(int id);

	ResponseEntity<?> deleteDepartmentById(int id);

}
