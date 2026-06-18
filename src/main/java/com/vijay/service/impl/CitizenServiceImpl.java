package com.vijay.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vijay.entity.CitizenEntity;
import com.vijay.repository.CitizenRepository;
import com.vijay.service.CitizenService;

@Service
public class CitizenServiceImpl implements CitizenService {
	@Autowired
	private CitizenRepository citizenRepository;

	@Override
	public CitizenEntity saveCitizen(CitizenEntity citizen) {
		return citizenRepository.save(citizen);
	}
}
