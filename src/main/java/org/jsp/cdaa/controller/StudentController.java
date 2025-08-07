
package org.jsp.cdaa.controller;

import org.jsp.cdaa.entity.StudentProfile;

import org.jsp.cdaa.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@PostMapping("/{uid}")
	public ResponseEntity<?> saveStudent(@RequestBody StudentProfile student,@PathVariable int uid){
		return service.saveStudent(student,uid);
	}
	
	@GetMapping
	public ResponseEntity<?> findAllStudent(){
		return service.findAllStudent();
	}
	
//	@PostMapping("/{id}")
//	public ResponseEntity<?> findStudentById(@PathVariable int id){
//		return service.findStudentById(id);
//	}
	
	@PatchMapping("/{sid}/{did}")    //partial Update
	public ResponseEntity<?> assignDepartmentToStudentProfile(@PathVariable(name="sid") int id,@PathVariable int did){
		return service.assignDepartmentToStudentProfile(id,did);
	}
	
	@PostMapping("/photo/{sid}")
	public ResponseEntity<?> uploadPhoto(@RequestParam MultipartFile file , @PathVariable int sid){
		return service.uploadPhoto(sid,file);
	}
	
	

}
