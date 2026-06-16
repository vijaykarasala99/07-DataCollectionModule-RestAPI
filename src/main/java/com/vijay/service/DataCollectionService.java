package com.vijay.service;

import java.util.List;

import com.vijay.dto.DataCollectionDTO;

public interface DataCollectionService {
	
	DataCollectionDTO saveDataCollection(DataCollectionDTO dto);

	DataCollectionDTO updateDataCollection(Long dataCollectionId, DataCollectionDTO dto);

	DataCollectionDTO getDataCollectionById(Long dataCollectionId);

	List<DataCollectionDTO> getAllDataCollections();

	String deleteDataCollection(Long dataCollectionId);
}
