package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.Course;
import org.springframework.http.ResponseEntity;

public interface CourseDao {


	Course saveCoursee(Course course);

	List<Course> findAllCourse();

	Optional<Course> findCourseById(int id);

}
