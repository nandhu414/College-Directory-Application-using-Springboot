package org.jsp.cdaa.serviceImpl;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.CourseDao;
import org.jsp.cdaa.dao.EnrollmentDao;
import org.jsp.cdaa.dao.StudentDao;
import org.jsp.cdaa.dao.UserDao;
import org.jsp.cdaa.entity.Course;
import org.jsp.cdaa.entity.Enrollmnet;
import org.jsp.cdaa.entity.StudentProfile;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.EnrollmentService;
import org.jsp.cdaa.utility.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentServiceImpl implements EnrollmentService{
	
	@Autowired
	private EnrollmentDao dao;
	
	@Autowired
	private StudentDao sdao;
	
	@Autowired
	private CourseDao cdao;

	@Override
	public ResponseEntity<?> saveEnrollment(int sid, int cid) {
		Optional<StudentProfile> optional1 = sdao.findStudentById(sid);
		if(optional1.isEmpty()) {
			throw new RuntimeException("Student Id Doesn't Exist");
		}
		StudentProfile studentProfile = optional1.get();
		if(studentProfile.getUser().getRole() !=Role.STUDENT) {
			throw new RuntimeException("Role doesn't Match"+studentProfile.getUser().getRole());
		}
		Optional<Course> optional2 = cdao.findCourseById(cid);
		if(optional2.isEmpty() ) {
			throw new RuntimeException("Course Id doesn't Exist");
		}
		Course course = optional2.get();
		
		Enrollmnet e=Enrollmnet.builder().student(studentProfile).course(course).build();
		e=dao.saveEnrollment(e);
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Enrollment Successfully").body(e).build());
	}

	@Override
	public ResponseEntity<?> findEnrollmentbyCourseId(int cid) {
		
//		List<Enrollmnet> enrollments= dao.findAllEnrollments();
//		
//		List<Enrollmnet> fEnrollments=new LinkedList<>();
//		
//		for(Enrollmnet e: enrollments) {
//			if(e.getCourse().getId() == cid) {
//				fEnrollments.add(e);
//			}
//		}
//		if(fEnrollments.isEmpty()) {
//			throw new RuntimeException("No Filter Enrollments found for the course id"+cid);
//		}
//		
//		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Enrollments are found based on course id").body(fEnrollments).build());
	
		Optional<Course> optional = cdao.findCourseById(cid);
		if(optional.isEmpty()) {
			throw new RuntimeException("course id is not found");
		}
		
		List<Enrollmnet>enrollments= dao.findEnrollmentbyCourseId(cid);
		if(enrollments.isEmpty()) {
			throw new RuntimeException("No Enrollments found for the course id"+cid);		}
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Enrollments are found based on course id").body(enrollments).build());

	
	}

	@Override
	public ResponseEntity<?> findEnrollmentByStudentId(int sid) {
		Optional<StudentProfile> optional = sdao.findStudentById(sid);
		if(optional.isEmpty()) {
			throw new RuntimeException("Student id not found");
		}

		List<Enrollmnet> enrollments=dao.findEnrollmentByStudentId(sid);
		if(enrollments.isEmpty()) {
			throw new RuntimeException("No Enrollments found for the student id" );
		}
		
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Enrollments are found based on student id").body(enrollments).build());
	}

	@Override
	public ResponseEntity<?> findAllEnrollments() {
		List<Enrollmnet> enrollment=dao.findAllEnrollments();
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Enrollments are found based on student id").body(enrollment).build());

	}

	@Override
	public ResponseEntity<?> findEnrollmentById(int id) {
		Optional<Enrollmnet> option=dao.findEnrollmentbyId(id);
		if(option.isEmpty()) {
			throw new RuntimeException("Student id not present");
		}
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Student found by id").body(option.get()).build());
	}

	@Override
	public ResponseEntity<?> deleteEnrollmentById(int id) {
		Optional<Enrollmnet> option=dao.findEnrollmentbyId(id);
		if(option.isEmpty()) {
			throw new RuntimeException("Student id not present");
		}
		 dao.deleteEnrollmentById(id);
			return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Student id deleted successfully").body(option.get()).build());
	}

}
