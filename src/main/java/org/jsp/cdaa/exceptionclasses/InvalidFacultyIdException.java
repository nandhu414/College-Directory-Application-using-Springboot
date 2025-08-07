package org.jsp.cdaa.exceptionclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class InvalidFacultyIdException extends RuntimeException{

	private String message="Invalid faculty id";
	@Override
	public String getMessage() {
		return this.message;
	}
}
