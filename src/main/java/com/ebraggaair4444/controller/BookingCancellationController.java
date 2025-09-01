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

import com.ebraggaair4444.domain.BookingCancellation;
import com.ebraggaair4444.dto.BookingCancellationDTO;
import com.ebraggaair4444.dto.BookingCancellationSearchDTO;
import com.ebraggaair4444.dto.BookingCancellationPageDTO;
import com.ebraggaair4444.service.BookingCancellationService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/bookingCancellation")
@RestController
public class BookingCancellationController {

	private final static Logger logger = LoggerFactory.getLogger(BookingCancellationController.class);

	@Autowired
	BookingCancellationService bookingCancellationService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<BookingCancellation> getAll() {

		List<BookingCancellation> bookingCancellations = bookingCancellationService.findAll();
		
		return bookingCancellations;	
	}

	@GetMapping(value = "/{bookingCancellationId}")
	@ResponseBody
	public BookingCancellationDTO getBookingCancellation(@PathVariable Integer bookingCancellationId) {
		
		return (bookingCancellationService.getBookingCancellationDTOById(bookingCancellationId));
	}

 	@RequestMapping(value = "/addBookingCancellation", method = RequestMethod.POST)
	public ResponseEntity<?> addBookingCancellation(@RequestBody BookingCancellationDTO bookingCancellationDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookingCancellationService.addBookingCancellation(bookingCancellationDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/bookingCancellations")
	public ResponseEntity<BookingCancellationPageDTO> getBookingCancellations(BookingCancellationSearchDTO bookingCancellationSearchDTO) {
 
		return bookingCancellationService.getBookingCancellations(bookingCancellationSearchDTO);
	}	

	@RequestMapping(value = "/updateBookingCancellation", method = RequestMethod.POST)
	public ResponseEntity<?> updateBookingCancellation(@RequestBody BookingCancellationDTO bookingCancellationDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookingCancellationService.updateBookingCancellation(bookingCancellationDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
