package org.jsp.cdaa.dao;

import java.util.List;
import java.util.Optional;

import org.jsp.cdaa.entity.Finding;
import org.jsp.cdaa.entity.User;

public interface UserDao {

	Optional<User> findByEmail(String email);

	User saveUser(User user);

	List<User> findAllUser();

	Optional<User> findUserUsernameAndPassword(String username, String password);

	Optional<User> findUserById(int id);

	Optional<User> findUsernameorEmail(String username);

	
}
