package com.vijay.exception;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class APIError {
	private String errorCode;
	private String errorMessage;
	private String errorDescription;
	private List<String> fieldErrors;
	private LocalDateTime timestamp;

	public APIError(String errorCode, String errorMessage, String errorDescription, List<String> fieldErrors,
			LocalDateTime timestamp) {

		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.errorDescription = errorDescription;
		this.fieldErrors = fieldErrors;
		this.timestamp = timestamp;
	}
}
