package org.jsp.cdaa.repository;

import java.util.Optional;

import org.jsp.cdaa.entity.Course;
import org.jsp.cdaa.entity.Finding;
import org.jsp.cdaa.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;

public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User> findByUsernameAndPassword(String username,String password);

	Optional<User> findByEmail(String email);


	@Query("select u from User u where u.username=?1 OR u.email =?1")
	Optional<User> findUsernameorEmail(String username);
	

	
	
}
