package org.jsp.cdaa.daoImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.AdministratorDao;
import org.jsp.cdaa.entity.AdministratorProfile;
import org.jsp.cdaa.repository.AdministratorProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AdministratorDaoImpl implements AdministratorDao{
	
	@Autowired
	private AdministratorProfileRepository repo;

	@Override
	public AdministratorProfile saveAdministrator(AdministratorProfile admin) {
		return repo.save(admin);
	}

	@Override
	public List<AdministratorProfile> findAllAdministrator() {
		return repo.findAll();
	}

	@Override
	public Optional<AdministratorProfile> findAdminById(int id) {
		return repo.findById(id);
	}

	@Override
	public void deleteAdminById(int id) {
		repo.deleteById(id);
		
	}

}
