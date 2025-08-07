package org.jsp.cdaa.repository;

import java.util.List;


import org.jsp.cdaa.entity.Enrollmnet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollmnet, Integer>{

	//@Query("select e from Enrollment e where e.course.id=:cid")
	List<Enrollmnet> findByCourseId(int cid);

	
	List<Enrollmnet> findByStudentId(int sid);
	
//	@Query("select e from Enrollment e where e.student.id=:uid")
//	List<Enrollmnet> findEnrollmentByUserId(int id);
//	
//	@Query("select e from Enrollment e where e.course.faculty.id=:fid")
//	List<Enrollmnet> findAllEnrollmentsByFacultyProfileId(int fid);

}
