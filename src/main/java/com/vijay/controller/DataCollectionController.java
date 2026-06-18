package com.vijay.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.vijay.constants.APIConstants;
import com.vijay.dto.DataCollectionDTO;
import com.vijay.service.DataCollectionService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(APIConstants.DC_MODULE_VERSION)
@Slf4j
public class DataCollectionController {

	@Autowired
	private DataCollectionService dataCollectionService;

	/**
	  @PostMapping(value = APIConstants.SAVE_DC, consumes =
	                     MediaType.MULTIPART_FORM_DATA_VALUE) 
	                     public DataCollectionDTO createDataCollection(
	                     @RequestParam Double annualIncome, @RequestParam Boolean citizenStatus, 
	                     @RequestParam Long citizenId, @RequestParam MultipartFile document) {
	                log.info(":::::::::: createDataCollection Executing !!!!!
	               ::::::::: "); DataCollectionDTO dto = new DataCollectionDTO();
	               dto.setAnnualIncome(annualIncome); dto.setCitizenId(citizenId);
	               dto.setCitizenStatus(citizenStatus); dto.setDocument(document);
	               return dataCollectionService.saveDataCollection(dto); }
	 */

	@PostMapping(value = APIConstants.SAVE_DC, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<DataCollectionDTO> createDataCollection(@RequestParam Double annualIncome,
			@RequestParam Boolean citizenStatus, @RequestParam Long citizenId, @RequestParam MultipartFile document) {

		log.info(":::::::::: createDataCollection Executing !!!!! :::::::::");

		DataCollectionDTO dto = new DataCollectionDTO();
		dto.setAnnualIncome(annualIncome);
		dto.setCitizenId(citizenId);
		dto.setCitizenStatus(citizenStatus);
		dto.setDocument(document);
		DataCollectionDTO response = dataCollectionService.saveDataCollection(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	
	@PutMapping(value = "/update/{dataCollectionId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public DataCollectionDTO updateDataCollection(@PathVariable Long dataCollectionId,
			@RequestParam Double annualIncome, @RequestParam Boolean citizenStatus, @RequestParam Long citizenId,
			@RequestParam(required = false) MultipartFile document) {
		log.info(":::::::::: updateDataCollection Executing !!!!! ::::::::: ");
		DataCollectionDTO dto = new DataCollectionDTO();
		dto.setAnnualIncome(annualIncome);
		dto.setCitizenId(citizenId);
		dto.setCitizenStatus(citizenStatus);
		dto.setDocument(document);
		return dataCollectionService.updateDataCollection(dataCollectionId, dto);
	}

	@GetMapping("/get/{dataCollectionId}")
	public DataCollectionDTO getById(@PathVariable Long dataCollectionId) {
		return dataCollectionService.getDataCollectionById(dataCollectionId);
	}

	@GetMapping("/getall")
	public List<DataCollectionDTO> getAll() {
		return dataCollectionService.getAllDataCollections();
	}

	@DeleteMapping("/delete/{dataCollectionId}")
	public String delete(@PathVariable Long dataCollectionId) {
		return dataCollectionService.deleteDataCollection(dataCollectionId);
	}
}