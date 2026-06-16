package com.vijay.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "citizens")
@Data
public class CitizenEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long citizenId;
	private String citizenName;
	private Long mobile;
}
