package com.vijay.service;
import java.util.List;

import com.vijay.dto.DataCollectionDTO;

public interface DataCollectionService {

	public DataCollectionDTO saveDataCollection(DataCollectionDTO dto);

	public DataCollectionDTO updateDataCollection(Long dataCollectionId, DataCollectionDTO dto);

	public DataCollectionDTO getDataCollectionById(Long dataCollectionId);

	public List<DataCollectionDTO> getAllDataCollections();

	public String deleteDataCollection(Long dataCollectionId);

}
