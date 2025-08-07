package org.jsp.cdaa.exceptionHandler;

import org.jsp.cdaa.exceptionclasses.InvalidFacultyIdException;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class FacultyExceptionHandler {
	
	@ExceptionHandler(org.jsp.cdaa.exceptionclasses.InvalidFacultyIdException.class)
	public ResponseEntity<?> InvalidFacultyIdException(InvalidFacultyIdException e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseStructure.builder().status(HttpStatus.NOT_FOUND.value()).message("Invalid Faculty Id").body(e.getMessage()).build());
	}
}
