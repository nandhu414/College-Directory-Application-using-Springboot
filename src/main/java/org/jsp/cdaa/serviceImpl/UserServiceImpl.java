package org.jsp.cdaa.serviceImpl;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.UserDao;
import org.jsp.cdaa.dto.Helper;
import org.jsp.cdaa.dto.UserLogin;
import org.jsp.cdaa.entity.AdministratorProfile;
import org.jsp.cdaa.entity.FacultyProfile;
import org.jsp.cdaa.entity.Finding;
import org.jsp.cdaa.entity.StudentProfile;
import org.jsp.cdaa.entity.User;
import org.jsp.cdaa.exceptionclasses.AdminIdNotFoundException;
import org.jsp.cdaa.exceptionclasses.InvalidCredentialException;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.UserService;
import org.jsp.cdaa.utility.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserDao dao;
	
	@Autowired
	private Helper helper;
	
//	edpl mpsi tilr byvy

	
//	
//	@Autowired
//	private AdministratorProfile adoa;
//	@Autowired
//	private FacultyProfile fdao;
//	@Autowired
//	private StudentProfile sdao;

	@Override
	public ResponseEntity<?> saveUser(User user) {
		//otp generated
		int otp=helper.getOtp();
		user.setOtp(otp);
		helper.sendAccountCreationEmail(user);
		
		
		
		
		
		
		
		user=dao.saveUser(user);
//		if(user.getRole()==Role.ADMINISTRATOR) {
//		adoa.saveAdmin(AdministratorProfile.builder().id(user.getId()).user(user).build());
//		}
//		else if(user.getRole()==Role.FACULTY) {
//			fdao.saveFaculty(FacultyProfile.builder().id(user.getId()).user(user).officehours(LocalTime.of(8, 30)).build());
//		}
//		else {
//			sdao.saveStudent(StudentProfile.builder().id(user.getId()).user(user).build());
//		}
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User Account create Successfully").body(user).build());
	}

	@Override
	public ResponseEntity<?> findAllUser() {
		List<User> user=dao.findAllUser();
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("These are all Users").body(user).build());
	}

	@Override
	public ResponseEntity<?> login(UserLogin login) {
		Optional<User> optional = dao.findUserUsernameAndPassword(login.getUsername(), login.getPassword());
		if (optional.isEmpty())
			throw InvalidCredentialException.builder().message("Invalid Credential").build();
		User user=optional.get();
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Successfully Verified").body(user).build());
	}

	@Override
	public ResponseEntity<?> findUserById(int id) {
		Optional<User> optional=dao.findUserById(id);
		if(optional.isEmpty()) {
			throw AdminIdNotFoundException.builder().message("Invalid Credential").build();
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User found successfully").body(optional).build());
	}

	@Override
	public ResponseEntity<?> findUsernameorEmail(Finding find) {
		Optional<User> optional=dao.findUsernameorEmail(find.getUsername());
		if(optional.isEmpty()) {
			throw AdminIdNotFoundException.builder().message("Invalid Credential").build();
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User found successfully").body(optional).build());
	
	}


	
	
	
}
