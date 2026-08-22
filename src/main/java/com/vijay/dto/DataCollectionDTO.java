package com.vijay.dto;

import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DataCollectionDTO {

	private Long dataCollectionId;

	@NotNull(message = "Annual income is required")
	@Positive(message = "Annual income must be greater than zero")
	private Double annualIncome;

	@NotNull(message = "Citizen status is required")
	private Boolean citizenStatus;

	@NotNull(message = "Citizen ID is required")
	@Positive(message = "Citizen ID must be greater than zero")
	private Long citizenId;

	@JsonIgnore
	private MultipartFile document;
}
