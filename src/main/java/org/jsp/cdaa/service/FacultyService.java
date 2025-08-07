package org.jsp.cdaa.service;

import org.jsp.cdaa.entity.FacultyProfile;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

public interface FacultyService {

	ResponseEntity<?> saveFaculty(FacultyProfile faculty, int uid);

	ResponseEntity<?> assignDepartmentoFaculty(int fid, int did);

	ResponseEntity<?> findAllFaculty();

	ResponseEntity<?> uploadFacultyPhoto(MultipartFile file, int fid);

}
