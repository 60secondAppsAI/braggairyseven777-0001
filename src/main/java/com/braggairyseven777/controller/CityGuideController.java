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

import com.braggairyseven777.domain.CityGuide;
import com.braggairyseven777.dto.CityGuideDTO;
import com.braggairyseven777.dto.CityGuideSearchDTO;
import com.braggairyseven777.dto.CityGuidePageDTO;
import com.braggairyseven777.service.CityGuideService;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/cityGuide")
@RestController
public class CityGuideController {

	private final static Logger logger = LoggerFactory.getLogger(CityGuideController.class);

	@Autowired
	CityGuideService cityGuideService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CityGuide> getAll() {

		List<CityGuide> cityGuides = cityGuideService.findAll();
		
		return cityGuides;	
	}

	@GetMapping(value = "/{cityGuideId}")
	@ResponseBody
	public CityGuideDTO getCityGuide(@PathVariable Integer cityGuideId) {
		
		return (cityGuideService.getCityGuideDTOById(cityGuideId));
	}

 	@RequestMapping(value = "/addCityGuide", method = RequestMethod.POST)
	public ResponseEntity<?> addCityGuide(@RequestBody CityGuideDTO cityGuideDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cityGuideService.addCityGuide(cityGuideDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/cityGuides")
	public ResponseEntity<CityGuidePageDTO> getCityGuides(CityGuideSearchDTO cityGuideSearchDTO) {
 
		return cityGuideService.getCityGuides(cityGuideSearchDTO);
	}	

	@RequestMapping(value = "/updateCityGuide", method = RequestMethod.POST)
	public ResponseEntity<?> updateCityGuide(@RequestBody CityGuideDTO cityGuideDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = cityGuideService.updateCityGuide(cityGuideDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
