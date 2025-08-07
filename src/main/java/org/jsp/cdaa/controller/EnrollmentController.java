package org.jsp.cdaa.controller;

import org.jsp.cdaa.entity.Course;
import org.jsp.cdaa.service.CourseService;
import org.jsp.cdaa.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/enrollment")
public class EnrollmentController {
	
	@Autowired
	private EnrollmentService service;
	
	@Autowired
	private CourseService cservice;
	
	@PostMapping("/{sid}/{cid}")
	public ResponseEntity<?> saveEnrollment(@PathVariable int sid,@PathVariable int cid){
		return service.saveEnrollment(sid,cid);
	}
	
	//id,all,delete
	@GetMapping
	public ResponseEntity<?> findAllEnrollments(){
		return service.findAllEnrollments();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findEnrollmentById(@PathVariable int id){
		return service.findEnrollmentById(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteEnrollmentById(@PathVariable int id){
		return service.deleteEnrollmentById(id);
	}

	// findEnrollmentbycourse
	@GetMapping("/courses/{cid}")
	public ResponseEntity<?> findEnrollmentbyCourseId(@PathVariable int cid){
		return service.findEnrollmentbyCourseId(cid);
	}
	
	//findEnrollmentsbystudent
	@GetMapping("/students/{sid}")
	public ResponseEntity<?> findEnrollmentByStudentId(@PathVariable int sid){
		return service.findEnrollmentByStudentId(sid);
	}
}
