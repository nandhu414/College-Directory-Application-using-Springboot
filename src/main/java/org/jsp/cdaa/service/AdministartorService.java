package org.jsp.cdaa.service;

import org.jsp.cdaa.entity.AdministratorProfile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface AdministartorService {

	ResponseEntity<?> saveAdministrator(AdministratorProfile admin, int uid);

	ResponseEntity<?> findAllAdministrator();

	ResponseEntity<?> findAdminById(int id);

	ResponseEntity<?> deleteAdminById(int id);

	ResponseEntity<?> assignDepartmenttoAdmin(int id, int did);

	ResponseEntity<?> uploadAdminPhoto(MultipartFile file, int id);

}
