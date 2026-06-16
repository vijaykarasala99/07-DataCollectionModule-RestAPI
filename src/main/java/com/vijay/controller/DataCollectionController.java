package com.vijay.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.vijay.dto.DataCollectionDTO;
import com.vijay.service.DataCollectionService;

@RestController
@RequestMapping("/api/v1")
public class DataCollectionController {

    @Autowired
    private DataCollectionService dataCollectionService;

    // CREATE
    @PostMapping(value="/save" ,consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public DataCollectionDTO createDataCollection(

            @RequestParam Double annualIncome,
            @RequestParam Boolean citizenStatus,
            @RequestParam Long citizenId,
            @RequestParam MultipartFile document) {

        DataCollectionDTO dto = new DataCollectionDTO();
        dto.setAnnualIncome(annualIncome);
        dto.setCitizenStatus(citizenStatus);
        dto.setCitizenId(citizenId);
        dto.setDocument(document);
        return dataCollectionService.saveDataCollection(dto);
    }

    // UPDATE
    @PutMapping(value = "/update/{dataCollectionId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public DataCollectionDTO updateDataCollection(
            @PathVariable Long dataCollectionId,
            @RequestParam Double annualIncome,
            @RequestParam Boolean citizenStatus,
            @RequestParam Long citizenId,
            @RequestParam(required = false) MultipartFile document) {
        DataCollectionDTO dto = new DataCollectionDTO();
        dto.setAnnualIncome(annualIncome);
        dto.setCitizenStatus(citizenStatus);
        dto.setCitizenId(citizenId);
        dto.setDocument(document);

        return dataCollectionService.updateDataCollection(dataCollectionId, dto);
    }

    // GET BY ID
    @GetMapping("/get/{dataCollectionId}")
    public DataCollectionDTO getById(@PathVariable Long dataCollectionId) {
        return dataCollectionService.getDataCollectionById(dataCollectionId);
    }

    // GET ALL
    @GetMapping("/getall")
    public List<DataCollectionDTO> getAll() {
        return dataCollectionService.getAllDataCollections();
    }

    // DELETE
    @DeleteMapping("/delete/{dataCollectionId}")
    public String delete(@PathVariable Long dataCollectionId) {
        return dataCollectionService.deleteDataCollection(dataCollectionId);
    }
}