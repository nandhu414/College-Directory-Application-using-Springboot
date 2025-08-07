package org.jsp.cdaa.service;

import org.jsp.cdaa.dto.UserLogin;
import org.jsp.cdaa.entity.Finding;
import org.jsp.cdaa.entity.User;
import org.springframework.http.ResponseEntity;

public interface UserService {

	ResponseEntity<?> saveUser(User user);

	ResponseEntity<?> findAllUser();

	ResponseEntity<?> login(UserLogin login);

	ResponseEntity<?> findUserById(int id);

	ResponseEntity<?> findUsernameorEmail(Finding find);

}
