package com.tradingjournal.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NullObjectException.class)
	public ResponseEntity<ErrorResponse> nullObjectException(NullObjectException ex){
		
		ErrorResponse er = new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage());
		
		return new ResponseEntity<ErrorResponse>(er,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> resourceNotFOundException(ResourceNotFoundException ex){
		
		ErrorResponse er = new ErrorResponse(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage());
		
		return new ResponseEntity<ErrorResponse>(er,HttpStatus.NOT_FOUND);
		
		
	}

}
