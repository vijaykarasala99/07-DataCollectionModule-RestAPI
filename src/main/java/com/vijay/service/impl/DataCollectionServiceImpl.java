package com.vijay.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.vijay.dto.DataCollectionDTO;
import com.vijay.entity.CitizenEntity;
import com.vijay.entity.DataCollectionEntity;
import com.vijay.exception.DataCollectionException;
import com.vijay.repository.CitizenRepository;
import com.vijay.repository.DataCollectionRepository;
import com.vijay.service.DataCollectionService;

@Service
public class DataCollectionServiceImpl implements DataCollectionService {

	@Autowired
	private DataCollectionRepository dataCollectionRepository;

	@Autowired
	private CitizenRepository citizenRepository;

/**
	@Override
	public DataCollectionDTO saveDataCollection(DataCollectionDTO dto) {

		DataCollectionEntity entity = new DataCollectionEntity();

		CitizenEntity citizen = citizenRepository.findById(dto.getCitizenId()).orElse(null);
		if (citizen != null) {
			entity.setCitizen(citizen);
		}

		entity.setAnnualIncome(dto.getAnnualIncome());
		entity.setCitizenStatus(dto.getCitizenStatus());
		entity.setCreatedDate(LocalDateTime.now());
		try {
			if (dto.getDocument() != null) {
				entity.setDocument(dto.getDocument().getBytes());
			}
		} catch (Exception e) {
			System.out.println("Error With Document Upload...");
		}

		DataCollectionEntity saved = dataCollectionRepository.save(entity);
		DataCollectionDTO response = new DataCollectionDTO();
		response.setAnnualIncome(saved.getAnnualIncome());
		response.setCitizenStatus(saved.getCitizenStatus());
		response.setDataCollectionId(saved.getDataCollectionId());
		response.setCitizenId(saved.getCitizen() != null ? saved.getCitizen().getCitizenId() : null);
		return response;
	}
*/
	
	@Override
	public DataCollectionDTO saveDataCollection(DataCollectionDTO dto) {

		DataCollectionEntity entity = new DataCollectionEntity();

		CitizenEntity citizen = citizenRepository.findById(dto.getCitizenId())
				.orElseThrow(() -> new DataCollectionException("Citizen Not Found"));
		
		entity.setCitizen(citizen);
		entity.setAnnualIncome(dto.getAnnualIncome());
		entity.setCitizenStatus(dto.getCitizenStatus());
		entity.setCreatedDate(LocalDateTime.now());
		try {
			if (dto.getDocument() != null) {
				entity.setDocument(dto.getDocument().getBytes());
			}
		} catch (Exception e) {
			throw new DataCollectionException("Document Upload Failed");
		}

		DataCollectionEntity saved = dataCollectionRepository.save(entity);
		DataCollectionDTO response = new DataCollectionDTO();
		response.setDataCollectionId(saved.getDataCollectionId());
		response.setAnnualIncome(saved.getAnnualIncome());
		response.setCitizenStatus(saved.getCitizenStatus());
		response.setCitizenId(saved.getCitizen().getCitizenId());
		return response;
	}
	
	
	
	@Override
	public DataCollectionDTO updateDataCollection(Long dataCollectionId, DataCollectionDTO dto) {

		DataCollectionEntity entity = dataCollectionRepository.findById(dataCollectionId).orElse(null);

		if (entity == null) {
			return new DataCollectionDTO();
		}

		CitizenEntity citizen = citizenRepository.findById(dto.getCitizenId()).orElse(null);
		if (citizen != null) {
			entity.setCitizen(citizen);
		}

		entity.setAnnualIncome(dto.getAnnualIncome());
		entity.setCitizenStatus(dto.getCitizenStatus());
		entity.setUpdatedDate(LocalDateTime.now());
		try {
			if (dto.getDocument() != null) {
				entity.setDocument(dto.getDocument().getBytes());
			}
		} catch (Exception e) {
			throw new DataCollectionException("Document Upload Failed");
		}

		DataCollectionEntity updated = dataCollectionRepository.save(entity);
		DataCollectionDTO response = new DataCollectionDTO();
		response.setAnnualIncome(updated.getAnnualIncome());
		response.setCitizenStatus(updated.getCitizenStatus());
		response.setDataCollectionId(updated.getDataCollectionId());
		response.setCitizenId(updated.getCitizen() != null ? updated.getCitizen().getCitizenId() : null);
		return response;
	}

	@Override
	public DataCollectionDTO getDataCollectionById(Long dataCollectionId) {

		DataCollectionEntity entity = dataCollectionRepository.findById(dataCollectionId).orElse(null);
		if (entity == null) {
			return new DataCollectionDTO();
		}
		DataCollectionDTO dto = new DataCollectionDTO();
		dto.setAnnualIncome(entity.getAnnualIncome());
		dto.setCitizenStatus(entity.getCitizenStatus());
		dto.setDataCollectionId(entity.getDataCollectionId());
		dto.setCitizenId(entity.getCitizen() != null ? entity.getCitizen().getCitizenId() : null);
		return dto;
	}

	@Override
	public List<DataCollectionDTO> getAllDataCollections() {
		List<DataCollectionDTO> list = new ArrayList<>();
		List<DataCollectionEntity> entities = dataCollectionRepository.findAll();
		for (DataCollectionEntity entity : entities) {
			DataCollectionDTO dto = new DataCollectionDTO();
			dto.setAnnualIncome(entity.getAnnualIncome());
			dto.setCitizenStatus(entity.getCitizenStatus());
			dto.setDataCollectionId(entity.getDataCollectionId());
			dto.setCitizenId(entity.getCitizen() != null ? entity.getCitizen().getCitizenId() : null);
			list.add(dto);
		}
		return list;
	}

	@Override
	public String deleteDataCollection(Long dataCollectionId) {
		DataCollectionEntity entity = dataCollectionRepository.findById(dataCollectionId).orElse(null);
        if(entity==null) {
        	return "Record Not Found";
        }
        dataCollectionRepository.delete(entity);
		return "Deleted Citizen Data Successfully!!!" + dataCollectionId;
	}
}