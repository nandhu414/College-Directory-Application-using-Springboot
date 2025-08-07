package org.jsp.cdaa.daoImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.StudentDao;
import org.jsp.cdaa.entity.StudentProfile;
import org.jsp.cdaa.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDaoImpl implements StudentDao{

	@Autowired
	private StudentRepository repo;

	@Override
	public StudentProfile saveStudent(StudentProfile student) {
		return repo.save(student);
	}

	@Override
	public List<StudentProfile> findAllStudent() {
		return repo.findAll();
	}

	@Override
	public Optional<StudentProfile> findStudentById(int id) {
		return repo.findById(id);
	}

	
}
