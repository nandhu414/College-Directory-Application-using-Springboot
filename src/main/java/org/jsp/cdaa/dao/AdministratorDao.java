package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.AdministratorProfile;

public interface AdministratorDao {

	AdministratorProfile saveAdministrator(AdministratorProfile admin);

	List<AdministratorProfile> findAllAdministrator();

	Optional<AdministratorProfile> findAdminById(int id);

	void deleteAdminById(int id);

}
