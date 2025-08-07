package org.jsp.cdaa.controller;

import org.jsp.cdaa.entity.Course;
import org.jsp.cdaa.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping("/course")
public class CourseController {

	@Autowired
	private CourseService service;
	
	@PostMapping
	public ResponseEntity<?> saveCourse(@RequestBody Course course){
		return service.saveCourse(course);
	}
	
	@GetMapping
	public ResponseEntity<?> findAllCourse(){
		return service.findAllCourse();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> FindCourseById(@PathVariable int id){
		return service.findCourseById(id);
	}
	
	@PatchMapping("/{cid}/{fid}")
	public ResponseEntity<?> assignFacultytoCourse(@PathVariable(name="cid") int id,@PathVariable(name="fid") int fid){
		return service.assignFacultytoCourse(id,fid);
	}
	
	
	@PatchMapping("{cid}/department/{did}")
	public ResponseEntity<?> assignDepartmentToCourse(@PathVariable int cid,@PathVariable int did){
		return service.assignDepartmentToCourse(cid,did);
	}
	
}
