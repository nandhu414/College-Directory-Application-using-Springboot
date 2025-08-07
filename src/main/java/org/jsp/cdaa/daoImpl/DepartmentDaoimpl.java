package org.jsp.cdaa.daoImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.DeptDao;
import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
@Repository
public class DepartmentDaoimpl implements DeptDao{

	@Autowired
	private DepartmentRepository repo;
	
	@Override
	public Department saveDepartment(Department department) {
		return repo.save(department);
	}

	@Override
	public List<Department> findAllDepartment() {
		return repo.findAll();
	}

	@Override
	public Optional<Department> findDepartmentById(int id) {
		return repo.findById(id);
	
	}

	@Override
	public void deleteDepartmentById(int id) {
		repo.deleteById(id);
	}
	

}
