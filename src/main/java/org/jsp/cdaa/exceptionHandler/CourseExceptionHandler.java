package org.jsp.cdaa.exceptionHandler;

import org.jsp.cdaa.exceptionclasses.InvalidCourseIdException;
import org.jsp.cdaa.responseStructure.ResponseStructure;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CourseExceptionHandler {
	
	public ResponseEntity<?> invalidCourseIdException(InvalidCourseIdException e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ResponseStructure.builder().status(HttpStatus.NOT_FOUND.value()).body(e.getMessage()).build());
	}
	

}
