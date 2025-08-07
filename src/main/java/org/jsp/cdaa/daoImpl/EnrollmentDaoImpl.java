package org.jsp.cdaa.daoImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.EnrollmentDao;
import org.jsp.cdaa.entity.Enrollmnet;
import org.jsp.cdaa.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class EnrollmentDaoImpl implements EnrollmentDao {

	@Autowired
	private EnrollmentRepository repo;

	@Override
	public Enrollmnet saveEnrollment(Enrollmnet e) {
		return repo.save(e);
	}

	@Override
	public List<Enrollmnet> findAllEnrollments() {
		return repo.findAll();
	}

	@Override
	public List<Enrollmnet> findEnrollmentbyCourseId(int cid) {
		return repo.findByCourseId(cid);
	}

	@Override
	public List<Enrollmnet> findEnrollmentByStudentId(int sid) {
		return repo.findByStudentId(sid);
	}

	@Override
	public Optional<Enrollmnet> findEnrollmentbyId(int id) {
		return repo.findById(id);
	}

	@Override
	public void deleteEnrollmentById(int id) {
		repo.deleteById(id);
		
	}
}
