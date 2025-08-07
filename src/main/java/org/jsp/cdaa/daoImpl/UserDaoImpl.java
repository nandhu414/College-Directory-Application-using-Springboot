package org.jsp.cdaa.daoImpl;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.dao.UserDao;
import org.jsp.cdaa.entity.Finding;
import org.jsp.cdaa.entity.User;
import org.jsp.cdaa.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserDaoImpl implements UserDao{

	@Autowired
	private UserRepository repo;

	@Override
	public Optional<User> findByEmail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public User saveUser(User user) {
		return repo.save(user);
	}

	@Override
	public List<User> findAllUser() {
		return repo.findAll();
	}

	@Override
	public Optional<User> findUserUsernameAndPassword(String username, String password) {
		return repo.findByUsernameAndPassword(username, password);
	}

	@Override
	public Optional<User> findUserById(int id) {
		return repo.findById(id);
	}

	@Override
	public Optional<User> findUsernameorEmail(String username) {
		// TODO Auto-generated method stub
		return repo.findUsernameorEmail(username);
	}

	

	
}
