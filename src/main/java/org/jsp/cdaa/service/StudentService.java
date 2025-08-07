package org.jsp.cdaa.service;

import org.jsp.cdaa.entity.StudentProfile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface StudentService {

	ResponseEntity<?> saveStudent(StudentProfile student, int uid);

	ResponseEntity<?> findAllStudent();

	ResponseEntity<?> findStudentById(int id);

	ResponseEntity<?> assignDepartmentToStudentProfile(int id, int did);

	ResponseEntity<?> uploadPhoto(int sid, MultipartFile file);

}
