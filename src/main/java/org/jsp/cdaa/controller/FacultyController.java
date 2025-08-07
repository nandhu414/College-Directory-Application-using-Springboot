

package org.jsp.cdaa.controller;

import org.jsp.cdaa.entity.FacultyProfile;
import org.jsp.cdaa.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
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
@RequestMapping("/faculty")
public class FacultyController {
	
	@Autowired
	private FacultyService service;

	@PostMapping("/{uid}")
	public ResponseEntity<?> saveFaculty(@RequestBody FacultyProfile faculty,@PathVariable int uid){
		return service.saveFaculty(faculty,uid);
	}
	
	@PatchMapping("/{fid}/{did}")
	public ResponseEntity<?> assignDepartmentoFaculty(@PathVariable int fid,@PathVariable int did){
		return service.assignDepartmentoFaculty(fid, did);
	}
	
	@GetMapping
	public ResponseEntity<?> findAllFaculty(){
		return service.findAllFaculty();
	}
	
	@PatchMapping("/photo/{fid}")
	public ResponseEntity<?> uploadFacultyPhoto(@RequestParam MultipartFile file,@PathVariable int fid){
		return service.uploadFacultyPhoto(file,fid);
	}
}
