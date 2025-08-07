package org.jsp.cdaa.controller;

import java.util.List;

import org.jsp.cdaa.entity.AdministratorProfile;
import org.jsp.cdaa.service.AdministartorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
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
@RequestMapping("/admin")
public class AdministratorController {
	
	@Autowired
	private AdministartorService service;
	
	@PostMapping("/{uid}")
	public ResponseEntity<?> saveAdministrator(@RequestBody AdministratorProfile admin,@PathVariable int uid){
		return service.saveAdministrator(admin,uid);
	}
	
	@GetMapping
	public ResponseEntity<?> findAllAdministrator(){
		return service.findAllAdministrator();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findAdminById(@PathVariable int id){
		return service.findAdminById(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteAdminById(@PathVariable int id){
		return service.deleteAdminById(id);
	}
	
	@PatchMapping("/{id}/{did}")
	public ResponseEntity<?> assignDepartmenttoAdmin(@PathVariable int id,@PathVariable int did){
		return service.assignDepartmenttoAdmin(id,did);
	}
	
	@PatchMapping("/photo/{id}")
	public ResponseEntity<?> uploadAdminPhoto(@RequestParam MultipartFile file,@PathVariable int id){
		return service.uploadAdminPhoto(file,id);
	}

}
