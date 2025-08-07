


package org.jsp.cdaa.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.DeptDao;
import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceimpl implements DepartmentService{

	@Autowired
	private DeptDao dao;
	
	@Override
	public ResponseEntity<?> saveDepartment(Department department) {
		department =dao.saveDepartment(department);
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("sucsessfully entered").body(department).build());
	}

	@Override
	public ResponseEntity<?> findAllDepartment() {
		List<Department> dept=dao.findAllDepartment();
	    return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("sucsessfully entered").body(dept).build());

	}

	@Override
	public ResponseEntity<?> findDepartmentById(int id) {
		Optional<Department> option=dao.findDepartmentById(id);
		if(option.isEmpty()) {
			throw new RuntimeException("Invalid Department Id");
		}
	    return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("sucsessfully entered").body(option.get()).build());

	}

	@Override
	public ResponseEntity<?> deleteDepartmentById(int id) {
		Optional<Department> option=dao.findDepartmentById(id);
		if(option.isEmpty()) {
			throw new RuntimeException("Invalid Department Id");
		}
		dao.deleteDepartmentById(id);
	    return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("sucsessfully deleted").build());

	}

}
