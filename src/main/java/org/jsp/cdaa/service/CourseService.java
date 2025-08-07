package org.jsp.cdaa.service;

import org.jsp.cdaa.entity.Course;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface CourseService {

	ResponseEntity<?> saveCourse(Course course);

	ResponseEntity<?> findAllCourse();

	ResponseEntity<?> findCourseById(int id);

	ResponseEntity<?> assignFacultytoCourse(int id, int fid);

	ResponseEntity<?> assignDepartmentToCourse(int cid, int did);

	
}
