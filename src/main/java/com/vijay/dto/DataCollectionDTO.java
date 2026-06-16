package com.vijay.dto;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Data;

@Data
public class DataCollectionDTO {

	private Long dataCollectionId;

	private Double annualIncome;

	private Boolean citizenStatus;
	
	private Long citizenId;
	
	@JsonIgnore
	private MultipartFile document;
}
