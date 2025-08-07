package org.jsp.cdaa.exceptionHandler;

import org.jsp.cdaa.exceptionclasses.InvalidCredentialException;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UserExceptionHandler {
	@ExceptionHandler(InvalidCredentialException.class)
	public ResponseEntity<?> invalidCredentialException(InvalidCredentialException e){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ResponseStructure.builder().status(HttpStatus.BAD_REQUEST.value()).body(e.getMessage()));
	}

}
