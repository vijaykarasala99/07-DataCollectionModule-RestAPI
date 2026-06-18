package com.vijay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.vijay.entity.CitizenEntity;
import com.vijay.service.CitizenService;

@RestController
public class CitizenController {

	@Autowired
	private CitizenService citizenService;
	
    @PostMapping("/citizen")
	public CitizenEntity saveCitizen(@RequestBody CitizenEntity citizen) {
		return citizenService.saveCitizen(citizen);
	}
}
