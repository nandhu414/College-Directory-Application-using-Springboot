package org.jsp.cdaa.exceptionclasses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvalidCredentialException extends RuntimeException{
	
	private String message="Invalid Crdential";
	
	@Override
	public String getMessage() {
		return this.message;
	}

}
