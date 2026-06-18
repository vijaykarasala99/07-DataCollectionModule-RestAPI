package com.vijay.dto;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DataCollectionDTO {

	private Long dataCollectionId;
	
	@NotNull(message = "Annual Income is Required")
	@Positive(message = "Annual Income Must be Greater Than Zero")
	private Double annualIncome;

	@NotNull(message = "Citizen Status is Required")
	private Boolean citizenStatus;
	
	@NotNull(message = "Citizen Id is Required")
	private Long citizenId;
	
	@JsonIgnore
	private MultipartFile document;
}
