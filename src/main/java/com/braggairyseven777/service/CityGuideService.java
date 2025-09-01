package com.braggairyseven777.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairyseven777.domain.CityGuide;
import com.braggairyseven777.dto.CityGuideDTO;
import com.braggairyseven777.dto.CityGuideSearchDTO;
import com.braggairyseven777.dto.CityGuidePageDTO;
import com.braggairyseven777.dto.CityGuideConvertCriteriaDTO;
import com.braggairyseven777.service.GenericService;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CityGuideService extends GenericService<CityGuide, Integer> {

	List<CityGuide> findAll();

	ResultDTO addCityGuide(CityGuideDTO cityGuideDTO, RequestDTO requestDTO);

	ResultDTO updateCityGuide(CityGuideDTO cityGuideDTO, RequestDTO requestDTO);

    Page<CityGuide> getAllCityGuides(Pageable pageable);

    Page<CityGuide> getAllCityGuides(Specification<CityGuide> spec, Pageable pageable);

	ResponseEntity<CityGuidePageDTO> getCityGuides(CityGuideSearchDTO cityGuideSearchDTO);
	
	List<CityGuideDTO> convertCityGuidesToCityGuideDTOs(List<CityGuide> cityGuides, CityGuideConvertCriteriaDTO convertCriteria);

	CityGuideDTO getCityGuideDTOById(Integer cityGuideId);







}





