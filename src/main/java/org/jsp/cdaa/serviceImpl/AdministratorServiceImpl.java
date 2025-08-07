package org.jsp.cdaa.serviceImpl;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.AdministratorDao;
import org.jsp.cdaa.dao.DeptDao;
import org.jsp.cdaa.dao.UserDao;
import org.jsp.cdaa.entity.AdministratorProfile;
import org.jsp.cdaa.entity.Department;
import org.jsp.cdaa.entity.User;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.jsp.cdaa.service.AdministartorService;
import org.jsp.cdaa.utility.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class AdministratorServiceImpl implements AdministartorService{

	@Autowired
	private AdministratorDao adao;

	@Autowired
	private UserDao udao;
	
	@Autowired
	private DeptDao ddao;
	
	@Override
	public ResponseEntity<?> saveAdministrator(AdministratorProfile admin,int uid) {
		Optional<User> optional1 = udao.findUserById(uid);
		if(optional1.isEmpty()) {
			throw new RuntimeException("User id Doesn't Exist");
		}
		if(optional1.get().getRole()!=Role.ADMINISTRATOR) {
			throw new RuntimeException("Role is not match");
		}
		admin.setUser(optional1.get());
		AdministratorProfile ad=adao.saveAdministrator(admin);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Saved Successfully").body(ad).build());
	}

	@Override
	public ResponseEntity<?> findAllAdministrator() {
		List<AdministratorProfile> admin=adao.findAllAdministrator();
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("View All Administrator").body(admin).build());
	}

	@Override
	public ResponseEntity<?> findAdminById(int id) {
		Optional<AdministratorProfile> optional=adao.findAdminById(id);
		if(optional.isEmpty()) {
			throw new RuntimeException("Invalid User Id");
		}
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User found successfully").body(optional.get()).build());
	}

	@Override
	public ResponseEntity<?> deleteAdminById(int id) {
		Optional<AdministratorProfile> optional=adao.findAdminById(id);
		if(optional.isEmpty()) {
			throw new RuntimeException("Invalid User Id");
		}
		adao.deleteAdminById(id);
		
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("User found successfully").build());
	}

	@Override
	public ResponseEntity<?> assignDepartmenttoAdmin(int id, int did) {
		
		Optional<AdministratorProfile> option1 = adao.findAdminById(id);
		if(option1.isEmpty()) {
			throw new RuntimeException("Admin id is not exist");
		}
		Optional<Department> option2 = ddao.findDepartmentById(did);
		if(option2.isEmpty()) {
			throw new RuntimeException("department id doesn't exist");
		}
		AdministratorProfile administratorProfile = option1.get();
		Department department = option2.get();
		administratorProfile.setDepartment(department);
		AdministratorProfile saveAdministrator = adao.saveAdministrator(administratorProfile);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("successfully department added").body(saveAdministrator).build());
	}

	@Override
	public ResponseEntity<?> uploadAdminPhoto(MultipartFile file, int id) {
		Optional<AdministratorProfile> optional = adao.findAdminById(id);
		if(optional.isEmpty()) {
			throw new RuntimeException("Admin id is doesn't exist");
		}
		AdministratorProfile administratorProfile = optional.get();
		
		String PathFolder="C:\\Users\\R.K.nandhu\\OneDrive\\Desktop\\UploadesImages";
		String filename=file.getOriginalFilename();
		String filepath=PathFolder+filename;
		File f=new File(filepath);
		
		try {
			file.transferTo(f);
		} catch (IllegalStateException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		administratorProfile.setPhoto(filepath);
		AdministratorProfile saveAdministrator = adao.saveAdministrator(administratorProfile);
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("successfully uploaded").body(saveAdministrator).build());
	}
		
	
}
