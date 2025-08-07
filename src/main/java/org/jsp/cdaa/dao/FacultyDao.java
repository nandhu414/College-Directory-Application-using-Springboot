package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.FacultyProfile;

public interface FacultyDao {

	Optional<FacultyProfile> findFacultyId(int fid);

	FacultyProfile saveFaculty(FacultyProfile faculty);

	List<FacultyProfile> findAllFaculty();

}
