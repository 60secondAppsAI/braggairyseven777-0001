package com.braggairyseven777.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairyseven777.util.Util;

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

import com.braggairyseven777.domain.ExperienceBooking;
import com.braggairyseven777.dto.ExperienceBookingDTO;
import com.braggairyseven777.dto.ExperienceBookingSearchDTO;
import com.braggairyseven777.dto.ExperienceBookingPageDTO;
import com.braggairyseven777.service.ExperienceBookingService;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/experienceBooking")
@RestController
public class ExperienceBookingController {

	private final static Logger logger = LoggerFactory.getLogger(ExperienceBookingController.class);

	@Autowired
	ExperienceBookingService experienceBookingService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ExperienceBooking> getAll() {

		List<ExperienceBooking> experienceBookings = experienceBookingService.findAll();
		
		return experienceBookings;	
	}

	@GetMapping(value = "/{experienceBookingId}")
	@ResponseBody
	public ExperienceBookingDTO getExperienceBooking(@PathVariable Integer experienceBookingId) {
		
		return (experienceBookingService.getExperienceBookingDTOById(experienceBookingId));
	}

 	@RequestMapping(value = "/addExperienceBooking", method = RequestMethod.POST)
	public ResponseEntity<?> addExperienceBooking(@RequestBody ExperienceBookingDTO experienceBookingDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = experienceBookingService.addExperienceBooking(experienceBookingDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/experienceBookings")
	public ResponseEntity<ExperienceBookingPageDTO> getExperienceBookings(ExperienceBookingSearchDTO experienceBookingSearchDTO) {
 
		return experienceBookingService.getExperienceBookings(experienceBookingSearchDTO);
	}	

	@RequestMapping(value = "/updateExperienceBooking", method = RequestMethod.POST)
	public ResponseEntity<?> updateExperienceBooking(@RequestBody ExperienceBookingDTO experienceBookingDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = experienceBookingService.updateExperienceBooking(experienceBookingDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
