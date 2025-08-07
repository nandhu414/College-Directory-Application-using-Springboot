package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.Enrollmnet;

public interface EnrollmentDao {

	Enrollmnet saveEnrollment(Enrollmnet e);

	List<Enrollmnet> findAllEnrollments();

	List<Enrollmnet> findEnrollmentbyCourseId(int cid);

	List<Enrollmnet> findEnrollmentByStudentId(int sid);

	Optional<Enrollmnet> findEnrollmentbyId(int id);

	void deleteEnrollmentById(int id);

}
