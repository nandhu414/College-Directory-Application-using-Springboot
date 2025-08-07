


package org.jsp.cdaa.serviceImpl;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.DeptDao;
import org.jsp.cdaa.dao.FacultyDao;
import org.jsp.cdaa.dao.UserDao;
import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.entity.FacultyProfile;
import org.jsp.cdaa.entity.User;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.FacultyService;
import org.jsp.cdaa.utility.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FacultyServiceImpl implements FacultyService{

	@Autowired
	private FacultyDao dao;
	
	@Autowired
	private UserDao udao;
	
	@Autowired
	private DeptDao ddao;

	@Override
	public ResponseEntity<?> saveFaculty(FacultyProfile faculty, int uid) {
		Optional<User> userById = udao.findUserById(uid);
		if(userById.isEmpty()) {
			throw new RuntimeException("User is not exist");
		}
		User user = userById.get();
		if(user.getRole()!=Role.FACULTY) {
			throw new RuntimeException("Invalid User Id, It doesn't match Student Role we found:"+user.getRole()+" but required Faculty");
		}
		
		faculty.setUser(user);
		faculty= dao.saveFaculty(faculty);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Success").body(faculty).build());
	}

	@Override
	public ResponseEntity<?> assignDepartmentoFaculty(int fid, int did) {
		Optional<FacultyProfile> option1 = dao.findFacultyId(fid);
		if(option1.isEmpty()) {
			throw new RuntimeException("Faculty id not exist");
		}
		Optional<Department> option2 = ddao.findDepartmentById(did);
		if(option2.isEmpty()) {
			throw new RuntimeException("Department Id Doesn't Exist");
		}
		FacultyProfile facultyProfile = option1.get();
		Department department = option2.get();
		facultyProfile.setDepartment(department);
		facultyProfile=dao.saveFaculty(facultyProfile);
		//return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Successfully Assigned depart to Faculty").body(facultyProfile).build());
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Success").body(facultyProfile).build());

	}

	@Override
	public ResponseEntity<?> findAllFaculty() {
		List<FacultyProfile> profile=dao.findAllFaculty();
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Success").body(profile).build());

	}

	@Override
	public ResponseEntity<?> uploadFacultyPhoto(MultipartFile file, int fid) {
		
		Optional<FacultyProfile> optional = dao.findFacultyId(fid);
		if(optional.isEmpty()) {
			throw new RuntimeException("Faculty id is doesn't exist");
		}
		FacultyProfile facultyProfile = optional.get();
		
		String folderPath="C:\\\\Users\\\\R.K.nandhu\\\\OneDrive\\\\Desktop\\\\UploadesImages\\\\";
		String filename=file.getOriginalFilename();
		String path=folderPath+filename;
		File f=new File(path);
		
		try {
			file.transferTo(f);
		} catch (IllegalStateException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	facultyProfile.setPhoto(path);
	FacultyProfile saveFaculty = dao.saveFaculty(facultyProfile);
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Successfully uploaded photo").body(saveFaculty).build());
	}

	
	
}
