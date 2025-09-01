package com.ebraggaair4444.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.ebraggaair4444.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.ebraggaair4444.domain.Amenities;
import com.ebraggaair4444.dto.AmenitiesDTO;
import com.ebraggaair4444.dto.AmenitiesSearchDTO;
import com.ebraggaair4444.dto.AmenitiesPageDTO;
import com.ebraggaair4444.service.AmenitiesService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/amenities")
@RestController
public class AmenitiesController {

	private final static Logger logger = LoggerFactory.getLogger(AmenitiesController.class);

	@Autowired
	AmenitiesService amenitiesService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Amenities> getAll() {

		List<Amenities> amenitiess = amenitiesService.findAll();
		
		return amenitiess;	
	}

	@GetMapping(value = "/{amenitiesId}")
	@ResponseBody
	public AmenitiesDTO getAmenities(@PathVariable Integer amenitiesId) {
		
		return (amenitiesService.getAmenitiesDTOById(amenitiesId));
	}

 	@RequestMapping(value = "/addAmenities", method = RequestMethod.POST)
	public ResponseEntity<?> addAmenities(@RequestBody AmenitiesDTO amenitiesDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = amenitiesService.addAmenities(amenitiesDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/amenitiess")
	public ResponseEntity<AmenitiesPageDTO> getAmenitiess(AmenitiesSearchDTO amenitiesSearchDTO) {
 
		return amenitiesService.getAmenitiess(amenitiesSearchDTO);
	}	

	@RequestMapping(value = "/updateAmenities", method = RequestMethod.POST)
	public ResponseEntity<?> updateAmenities(@RequestBody AmenitiesDTO amenitiesDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = amenitiesService.updateAmenities(amenitiesDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
