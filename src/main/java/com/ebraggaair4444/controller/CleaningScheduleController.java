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

import com.ebraggaair4444.domain.CleaningSchedule;
import com.ebraggaair4444.dto.CleaningScheduleDTO;
import com.ebraggaair4444.dto.CleaningScheduleSearchDTO;
import com.ebraggaair4444.dto.CleaningSchedulePageDTO;
import com.ebraggaair4444.service.CleaningScheduleService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/cleaningSchedule")
@RestController
public class CleaningScheduleController {

	private final static Logger logger = LoggerFactory.getLogger(CleaningScheduleController.class);

	@Autowired
	CleaningScheduleService cleaningScheduleService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CleaningSchedule> getAll() {

		List<CleaningSchedule> cleaningSchedules = cleaningScheduleService.findAll();
		
		return cleaningSchedules;	
	}

	@GetMapping(value = "/{cleaningScheduleId}")
	@ResponseBody
	public CleaningScheduleDTO getCleaningSchedule(@PathVariable Integer cleaningScheduleId) {
		
		return (cleaningScheduleService.getCleaningScheduleDTOById(cleaningScheduleId));
	}

 	@RequestMapping(value = "/addCleaningSchedule", method = RequestMethod.POST)
	public ResponseEntity<?> addCleaningSchedule(@RequestBody CleaningScheduleDTO cleaningScheduleDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cleaningScheduleService.addCleaningSchedule(cleaningScheduleDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/cleaningSchedules")
	public ResponseEntity<CleaningSchedulePageDTO> getCleaningSchedules(CleaningScheduleSearchDTO cleaningScheduleSearchDTO) {
 
		return cleaningScheduleService.getCleaningSchedules(cleaningScheduleSearchDTO);
	}	

	@RequestMapping(value = "/updateCleaningSchedule", method = RequestMethod.POST)
	public ResponseEntity<?> updateCleaningSchedule(@RequestBody CleaningScheduleDTO cleaningScheduleDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cleaningScheduleService.updateCleaningSchedule(cleaningScheduleDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
