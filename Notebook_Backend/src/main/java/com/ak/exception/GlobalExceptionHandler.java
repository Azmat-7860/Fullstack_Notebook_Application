package com.ak.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ak.entity.ErrorResponseEntity;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(exception = UserNotFoundException.class)
	public ResponseEntity<ErrorResponseEntity> handleUserNotFound(UserNotFoundException ex) {

		//Create Object of error response entity
		ErrorResponseEntity er = new ErrorResponseEntity(ex.getMessage(), HttpStatus.NOT_FOUND, LocalDateTime.now());

		return new ResponseEntity<>(er, HttpStatus.NOT_FOUND);

	}
	@ExceptionHandler(exception = InvalidCredentialsException.class)
	public ResponseEntity<ErrorResponseEntity> handleInvalidCredentials(InvalidCredentialsException ex) {
		
		//Create Object of error response entity
		ErrorResponseEntity er = new ErrorResponseEntity(ex.getMessage(), HttpStatus.UNAUTHORIZED, LocalDateTime.now());
		
		return new ResponseEntity<>(er, HttpStatus.UNAUTHORIZED);
		
	}

}
