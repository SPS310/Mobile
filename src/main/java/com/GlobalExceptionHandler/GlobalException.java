package com.GlobalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
	@ExceptionHandler(NameNotFoundException.class)		//inseat of try block
	public ResponseEntity<Object> rest(NameNotFoundException e) //inseat of catch block
	{
		return new ResponseEntity<Object> (e.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(PriceNotFountException.class)
	public ResponseEntity<Object> exprice(PriceNotFountException p)
	{
		return new ResponseEntity<Object> (p.getMessage(),HttpStatus.ALREADY_REPORTED);
	}
}

