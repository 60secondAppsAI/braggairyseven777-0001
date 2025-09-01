package com.braggairyseven777.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.service.GenericService;
import com.braggairyseven777.service.impl.GenericServiceImpl;
import com.braggairyseven777.dao.CityGuideDAO;
import com.braggairyseven777.domain.CityGuide;
import com.braggairyseven777.dto.CityGuideDTO;
import com.braggairyseven777.dto.CityGuideSearchDTO;
import com.braggairyseven777.dto.CityGuidePageDTO;
import com.braggairyseven777.dto.CityGuideConvertCriteriaDTO;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import com.braggairyseven777.service.CityGuideService;
import com.braggairyseven777.util.ControllerUtils;





@Service
public class CityGuideServiceImpl extends GenericServiceImpl<CityGuide, Integer> implements CityGuideService {

    private final static Logger logger = LoggerFactory.getLogger(CityGuideServiceImpl.class);

	@Autowired
	CityGuideDAO cityGuideDao;

	


	@Override
	public GenericDAO<CityGuide, Integer> getDAO() {
		return (GenericDAO<CityGuide, Integer>) cityGuideDao;
	}
	
	public List<CityGuide> findAll () {
		List<CityGuide> cityGuides = cityGuideDao.findAll();
		
		return cityGuides;	
		
	}

	public ResultDTO addCityGuide(CityGuideDTO cityGuideDTO, RequestDTO requestDTO) {

		CityGuide cityGuide = new CityGuide();

		cityGuide.setCityGuideId(cityGuideDTO.getCityGuideId());


		cityGuide.setCityName(cityGuideDTO.getCityName());


		cityGuide.setContents(cityGuideDTO.getContents());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		cityGuide = cityGuideDao.save(cityGuide);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CityGuide> getAllCityGuides(Pageable pageable) {
		return cityGuideDao.findAll(pageable);
	}

	public Page<CityGuide> getAllCityGuides(Specification<CityGuide> spec, Pageable pageable) {
		return cityGuideDao.findAll(spec, pageable);
	}

	public ResponseEntity<CityGuidePageDTO> getCityGuides(CityGuideSearchDTO cityGuideSearchDTO) {
	
			Integer cityGuideId = cityGuideSearchDTO.getCityGuideId(); 
 			String cityName = cityGuideSearchDTO.getCityName(); 
 			String contents = cityGuideSearchDTO.getContents(); 
 			String sortBy = cityGuideSearchDTO.getSortBy();
			String sortOrder = cityGuideSearchDTO.getSortOrder();
			String searchQuery = cityGuideSearchDTO.getSearchQuery();
			Integer page = cityGuideSearchDTO.getPage();
			Integer size = cityGuideSearchDTO.getSize();

	        Specification<CityGuide> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cityGuideId, "cityGuideId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, cityName, "cityName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, contents, "contents"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("cityName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("contents")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CityGuide> cityGuides = this.getAllCityGuides(spec, pageable);
		
		//System.out.println(String.valueOf(cityGuides.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(cityGuides.getTotalPages()));
		
		List<CityGuide> cityGuidesList = cityGuides.getContent();
		
		CityGuideConvertCriteriaDTO convertCriteria = new CityGuideConvertCriteriaDTO();
		List<CityGuideDTO> cityGuideDTOs = this.convertCityGuidesToCityGuideDTOs(cityGuidesList,convertCriteria);
		
		CityGuidePageDTO cityGuidePageDTO = new CityGuidePageDTO();
		cityGuidePageDTO.setCityGuides(cityGuideDTOs);
		cityGuidePageDTO.setTotalElements(cityGuides.getTotalElements());
		return ResponseEntity.ok(cityGuidePageDTO);
	}

	public List<CityGuideDTO> convertCityGuidesToCityGuideDTOs(List<CityGuide> cityGuides, CityGuideConvertCriteriaDTO convertCriteria) {
		
		List<CityGuideDTO> cityGuideDTOs = new ArrayList<CityGuideDTO>();
		
		for (CityGuide cityGuide : cityGuides) {
			cityGuideDTOs.add(convertCityGuideToCityGuideDTO(cityGuide,convertCriteria));
		}
		
		return cityGuideDTOs;

	}
	
	public CityGuideDTO convertCityGuideToCityGuideDTO(CityGuide cityGuide, CityGuideConvertCriteriaDTO convertCriteria) {
		
		CityGuideDTO cityGuideDTO = new CityGuideDTO();
		
		cityGuideDTO.setCityGuideId(cityGuide.getCityGuideId());

	
		cityGuideDTO.setCityName(cityGuide.getCityName());

	
		cityGuideDTO.setContents(cityGuide.getContents());

	

		
		return cityGuideDTO;
	}

	public ResultDTO updateCityGuide(CityGuideDTO cityGuideDTO, RequestDTO requestDTO) {
		
		CityGuide cityGuide = cityGuideDao.getById(cityGuideDTO.getCityGuideId());

		cityGuide.setCityGuideId(ControllerUtils.setValue(cityGuide.getCityGuideId(), cityGuideDTO.getCityGuideId()));

		cityGuide.setCityName(ControllerUtils.setValue(cityGuide.getCityName(), cityGuideDTO.getCityName()));

		cityGuide.setContents(ControllerUtils.setValue(cityGuide.getContents(), cityGuideDTO.getContents()));



        cityGuide = cityGuideDao.save(cityGuide);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CityGuideDTO getCityGuideDTOById(Integer cityGuideId) {
	
		CityGuide cityGuide = cityGuideDao.getById(cityGuideId);
			
		
		CityGuideConvertCriteriaDTO convertCriteria = new CityGuideConvertCriteriaDTO();
		return(this.convertCityGuideToCityGuideDTO(cityGuide,convertCriteria));
	}







}
