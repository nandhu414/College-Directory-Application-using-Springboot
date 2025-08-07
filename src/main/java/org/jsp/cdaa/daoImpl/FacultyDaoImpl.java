package org.jsp.cdaa.daoImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.FacultyDao;
import org.jsp.cdaa.entity.FacultyProfile;
import org.jsp.cdaa.repository.FacultyProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
@Repository
public class FacultyDaoImpl implements FacultyDao{

	@Autowired
	private FacultyProfileRepository repo;
	@Override
	public Optional<FacultyProfile> findFacultyId(int fid) {
		return repo.findById(fid);
	}
	@Override
	public FacultyProfile saveFaculty(FacultyProfile faculty) {
		return repo.save(faculty);
	}
	@Override
	public List<FacultyProfile> findAllFaculty() {
		return repo.findAll();
	}

}
