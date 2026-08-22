package com.vijay.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * For Enterprise Level Use this
	 */
	@ExceptionHandler(DataNotFoundException.class)
	public ResponseEntity<APIError> handleDataNotFoundException(DataNotFoundException ex, WebRequest request) {
		String errorCode = "DATA_NOT_FOUND - 4001";
		String errorMessage = ex.getMessage();
		String errorDescription = request.getDescription(false);
		List<String> fieldErrors = null;
		return prepareResponseEntity(errorCode, errorMessage, errorDescription, fieldErrors, HttpStatus.NOT_FOUND);
	}

	private ResponseEntity<APIError> prepareResponseEntity(String errorCode, String errorMessage,
			String errorDescription, List<String> fieldErrors, HttpStatus status) {

		APIError apiError = new APIError(errorCode, errorMessage, errorDescription, fieldErrors, LocalDateTime.now());

		return ResponseEntity.status(status).body(apiError);
	}

	
	/**
	 * Author : Vijay ( Use this for simple way of approach )
	 */

//	@ExceptionHandler(DataNotFoundException.class)
//	public ResponseEntity<String> handleDataNotFoundException(DataNotFoundException ex) {
//		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
//	}

}
