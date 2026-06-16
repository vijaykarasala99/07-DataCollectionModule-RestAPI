package com.vijay.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name ="data_collection")
@Data
public class DataCollectionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long dataCollectionId;
	
	private Double annualIncome;
	
	private Boolean citizenStatus;
	
	@Lob
    private byte[] document;
	
	@ManyToOne
	@JoinColumn(name="citizen_id")
	private CitizenEntity citizen;
	
	private LocalDateTime createdDate;
	private LocalDateTime updatedDate;
}
