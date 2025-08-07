package org.jsp.cdaa.exceptionHandler;

import org.jsp.cdaa.exceptionclasses.AdminIdNotFoundException;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AdministartorExceptionHandler {

	@ExceptionHandler(AdminIdNotFoundException.class)
	public ResponseEntity<?> AdminIdNotFoundException(AdminIdNotFoundException e){
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value()).message("Invalid Credential").body(e.getMessage()).build());
	}
}
