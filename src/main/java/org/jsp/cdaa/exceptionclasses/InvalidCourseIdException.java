package org.jsp.cdaa.exceptionclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvalidCourseIdException extends RuntimeException{

	private String message="Course Id is Not present";

	public String getMessage() {
		return this.message;
	}
}
