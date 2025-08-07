package org.jsp.cdaa.controller;

import org.jsp.cdaa.dto.UserLogin;
import org.jsp.cdaa.entity.Finding;
import org.jsp.cdaa.entity.User;
import org.jsp.cdaa.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping(value="/user")
public class UserController {
	
	@Autowired
	private UserService service;

	@PostMapping
	public ResponseEntity<?> saveUser(@RequestBody User user){
		return service.saveUser(user);
	}
	
	@PostMapping(value="/login")
	public ResponseEntity<?> login(@RequestBody UserLogin login){
		return service.login(login);
	}
	
	@GetMapping
	public ResponseEntity<?> findAllUser(){
		return service.findAllUser();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findUserById(@PathVariable int id){
		return service.findUserById(id);
	}
	
	@GetMapping("/find")
	public ResponseEntity<?> findUsernameorEmail(@RequestBody Finding find ){
		return service.findUsernameorEmail(find);
	}
	
	
	
}
