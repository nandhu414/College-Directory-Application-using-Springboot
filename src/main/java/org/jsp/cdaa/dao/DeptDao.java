package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.Department;

public interface DeptDao {

	Department saveDepartment(Department department);

	List<Department> findAllDepartment();

	Optional<Department> findDepartmentById(int id);

	void deleteDepartmentById(int id);

}
