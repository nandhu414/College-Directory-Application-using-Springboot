package org.jsp.cdaa.serviceImpl;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.DeptDao;
import org.jsp.cdaa.dao.StudentDao;
import org.jsp.cdaa.dao.UserDao;
import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.entity.StudentProfile;
import org.jsp.cdaa.entity.User;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.StudentService;
import org.jsp.cdaa.utility.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class StudentServiceImpl implements StudentService{

	@Autowired
	private StudentDao dao;
	
	@Autowired
	private DeptDao ddao;
	
	@Autowired
	private UserDao udao;

	@Override
	public ResponseEntity<?> saveStudent(StudentProfile student,int uid) {
		Optional<User> optional = udao.findUserById(uid);
		
		if(optional.isEmpty()) {
			throw new RuntimeException("Invalid User Id Unable to save Student Profile");
		}
		
		User user = optional.get();
		if(user.getRole()!=Role.STUDENT) {
			throw new RuntimeException("Invalid User Id, It doesn't match Student Role we found:"+user.getRole()+" but required Students");
		}
		student.setUser(user);
		student=dao.saveStudent(student);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("suucessfully saved std data").body(student).build());
	}

	@Override
	public ResponseEntity<?> findAllStudent() {
		List<StudentProfile> option=dao.findAllStudent();
		if(option.isEmpty()) {
			throw new RuntimeException("No Students are Presented");
		}
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("These are all std data").body(option).build());

	}

	@Override
	public ResponseEntity<?> findStudentById(int id) {
		Optional<StudentProfile> option=dao.findStudentById(id);
		if(option.isEmpty()) {
			throw new RuntimeException("Invalid Id");
		}
		
	return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("suucessfully saved std data").body(option.get()).build());

	}

	@Override
	public ResponseEntity<?> assignDepartmentToStudentProfile(int id, int did) {
		Optional<Department> option1=ddao.findDepartmentById(did);
		if(option1.isEmpty()) {
			throw new RuntimeException("Department doesnot exist");
		}
		Optional<StudentProfile> option2=dao.findStudentById(id);
		if(option2.isEmpty()) {
			throw new RuntimeException("Student doesnot exist");
		}
		Department department = option1.get();
		StudentProfile student = option2.get();
		student.setDepartment(department);
		student = dao.saveStudent(student);
		
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Successfully assigned department to Student Profile").body(student).build());
	}

	@Override
	public ResponseEntity<?> uploadPhoto(int sid, MultipartFile file) {
		Optional<StudentProfile> optional = dao.findStudentById(sid);
		if(optional.isEmpty()) {
			throw new RuntimeException("Student id is not exist");
		}
		StudentProfile studentProfile = optional.get();
		
		//upload photo to folder
		String folderPath="C:\\Users\\R.K.nandhu\\OneDrive\\Desktop\\UploadesImages\\";
		String fileName = file.getOriginalFilename();
		String filePath=folderPath+fileName;
		File f=new File(filePath);
		try {
			
			file.transferTo(f);
			
		} catch (IllegalStateException | IOException e) {
			e.printStackTrace();
		}
		
		//file transfer to student profile
		studentProfile.setPhoto(filePath);
		dao.saveStudent(studentProfile);
		
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Student photo Upload successfully").body(studentProfile).build());
	}

	
}










