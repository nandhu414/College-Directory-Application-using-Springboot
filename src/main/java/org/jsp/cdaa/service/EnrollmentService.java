package org.jsp.cdaa.service;

import org.springframework.http.ResponseEntity;

public interface EnrollmentService {

	ResponseEntity<?> saveEnrollment(int sid, int cid);

	ResponseEntity<?> findEnrollmentbyCourseId(int cid);

	ResponseEntity<?> findEnrollmentByStudentId(int sid);

	ResponseEntity<?> findAllEnrollments();

	ResponseEntity<?> findEnrollmentById(int id);

	ResponseEntity<?> deleteEnrollmentById(int id);

}
