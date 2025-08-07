
package org.jsp.cdaa.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.CourseDao;
import org.jsp.cdaa.dao.DeptDao;
import org.jsp.cdaa.dao.FacultyDao;
import org.jsp.cdaa.entity.Course;
import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.entity.FacultyProfile;
import org.jsp.cdaa.exceptionclasses.InvalidCourseIdException;
import org.jsp.cdaa.exceptionclasses.InvalidFacultyIdException;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService{

	@Autowired
	private CourseDao dao;
	
	@Autowired
	private FacultyDao fdao;
	
	@Autowired
	private DeptDao ddao;
	
	@Override
	public ResponseEntity<?> saveCourse(Course course) {
		course=dao.saveCoursee(course);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User Saved Successfully").body(course).build());
		
	}

	@Override
	public ResponseEntity<?> findAllCourse() {
		List<Course> c=dao.findAllCourse();
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("These are All Courses").body(c).build());
	}

	@Override
	public ResponseEntity<?> findCourseById(int id) {
		Optional<Course> option=dao.findCourseById(id);
		if(option.isEmpty()) {
			throw InvalidCourseIdException.builder().message("Course id is invalid").build();
		}
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User Id is Found").body(option).build());
	}

	@Override
	public ResponseEntity<?> assignFacultytoCourse(int id, int fid) {
			
		Optional<FacultyProfile> option1=fdao.findFacultyId(fid);
		if(option1.isEmpty()) {
			throw InvalidFacultyIdException.builder().build();
		}
		Optional<Course> option2=dao.findCourseById(id);
		FacultyProfile facultyProfile = option1.get();
		Course course = option2.get();
		course.setFaculty(facultyProfile);
		Course saveCoursee = dao.saveCoursee(course);
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Assign Successfully").body(saveCoursee).build());
	}

	@Override
	public ResponseEntity<?> assignDepartmentToCourse(int cid, int did) {
		Optional<Course> optional1 = dao.findCourseById(cid);
		if(optional1.isEmpty()) {
			throw new RuntimeException("course is not present");
		}
		Optional<Department> optional2 = ddao.findDepartmentById(did);
		if(optional2.isEmpty()) {
			throw new RuntimeException("department is not found");
		}
		Course course = optional1.get();
		Department department = optional2.get();
		course.setDepartment(department);
		Course saveCoursee = dao.saveCoursee(course);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Assign Successfully").body(saveCoursee).build());
	}

}
