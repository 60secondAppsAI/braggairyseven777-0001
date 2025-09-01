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
import com.braggairyseven777.dao.ExperienceBookingDAO;
import com.braggairyseven777.domain.ExperienceBooking;
import com.braggairyseven777.dto.ExperienceBookingDTO;
import com.braggairyseven777.dto.ExperienceBookingSearchDTO;
import com.braggairyseven777.dto.ExperienceBookingPageDTO;
import com.braggairyseven777.dto.ExperienceBookingConvertCriteriaDTO;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import com.braggairyseven777.service.ExperienceBookingService;
import com.braggairyseven777.util.ControllerUtils;





@Service
public class ExperienceBookingServiceImpl extends GenericServiceImpl<ExperienceBooking, Integer> implements ExperienceBookingService {

    private final static Logger logger = LoggerFactory.getLogger(ExperienceBookingServiceImpl.class);

	@Autowired
	ExperienceBookingDAO experienceBookingDao;

	


	@Override
	public GenericDAO<ExperienceBooking, Integer> getDAO() {
		return (GenericDAO<ExperienceBooking, Integer>) experienceBookingDao;
	}
	
	public List<ExperienceBooking> findAll () {
		List<ExperienceBooking> experienceBookings = experienceBookingDao.findAll();
		
		return experienceBookings;	
		
	}

	public ResultDTO addExperienceBooking(ExperienceBookingDTO experienceBookingDTO, RequestDTO requestDTO) {

		ExperienceBooking experienceBooking = new ExperienceBooking();

		experienceBooking.setExperienceBookingId(experienceBookingDTO.getExperienceBookingId());


		experienceBooking.setBookingDate(experienceBookingDTO.getBookingDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		experienceBooking = experienceBookingDao.save(experienceBooking);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ExperienceBooking> getAllExperienceBookings(Pageable pageable) {
		return experienceBookingDao.findAll(pageable);
	}

	public Page<ExperienceBooking> getAllExperienceBookings(Specification<ExperienceBooking> spec, Pageable pageable) {
		return experienceBookingDao.findAll(spec, pageable);
	}

	public ResponseEntity<ExperienceBookingPageDTO> getExperienceBookings(ExperienceBookingSearchDTO experienceBookingSearchDTO) {
	
			Integer experienceBookingId = experienceBookingSearchDTO.getExperienceBookingId(); 
   			String sortBy = experienceBookingSearchDTO.getSortBy();
			String sortOrder = experienceBookingSearchDTO.getSortOrder();
			String searchQuery = experienceBookingSearchDTO.getSearchQuery();
			Integer page = experienceBookingSearchDTO.getPage();
			Integer size = experienceBookingSearchDTO.getSize();

	        Specification<ExperienceBooking> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, experienceBookingId, "experienceBookingId"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<ExperienceBooking> experienceBookings = this.getAllExperienceBookings(spec, pageable);
		
		//System.out.println(String.valueOf(experienceBookings.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(experienceBookings.getTotalPages()));
		
		List<ExperienceBooking> experienceBookingsList = experienceBookings.getContent();
		
		ExperienceBookingConvertCriteriaDTO convertCriteria = new ExperienceBookingConvertCriteriaDTO();
		List<ExperienceBookingDTO> experienceBookingDTOs = this.convertExperienceBookingsToExperienceBookingDTOs(experienceBookingsList,convertCriteria);
		
		ExperienceBookingPageDTO experienceBookingPageDTO = new ExperienceBookingPageDTO();
		experienceBookingPageDTO.setExperienceBookings(experienceBookingDTOs);
		experienceBookingPageDTO.setTotalElements(experienceBookings.getTotalElements());
		return ResponseEntity.ok(experienceBookingPageDTO);
	}

	public List<ExperienceBookingDTO> convertExperienceBookingsToExperienceBookingDTOs(List<ExperienceBooking> experienceBookings, ExperienceBookingConvertCriteriaDTO convertCriteria) {
		
		List<ExperienceBookingDTO> experienceBookingDTOs = new ArrayList<ExperienceBookingDTO>();
		
		for (ExperienceBooking experienceBooking : experienceBookings) {
			experienceBookingDTOs.add(convertExperienceBookingToExperienceBookingDTO(experienceBooking,convertCriteria));
		}
		
		return experienceBookingDTOs;

	}
	
	public ExperienceBookingDTO convertExperienceBookingToExperienceBookingDTO(ExperienceBooking experienceBooking, ExperienceBookingConvertCriteriaDTO convertCriteria) {
		
		ExperienceBookingDTO experienceBookingDTO = new ExperienceBookingDTO();
		
		experienceBookingDTO.setExperienceBookingId(experienceBooking.getExperienceBookingId());

	
		experienceBookingDTO.setBookingDate(experienceBooking.getBookingDate());

	

		
		return experienceBookingDTO;
	}

	public ResultDTO updateExperienceBooking(ExperienceBookingDTO experienceBookingDTO, RequestDTO requestDTO) {
		
		ExperienceBooking experienceBooking = experienceBookingDao.getById(experienceBookingDTO.getExperienceBookingId());

		experienceBooking.setExperienceBookingId(ControllerUtils.setValue(experienceBooking.getExperienceBookingId(), experienceBookingDTO.getExperienceBookingId()));

		experienceBooking.setBookingDate(ControllerUtils.setValue(experienceBooking.getBookingDate(), experienceBookingDTO.getBookingDate()));



        experienceBooking = experienceBookingDao.save(experienceBooking);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ExperienceBookingDTO getExperienceBookingDTOById(Integer experienceBookingId) {
	
		ExperienceBooking experienceBooking = experienceBookingDao.getById(experienceBookingId);
			
		
		ExperienceBookingConvertCriteriaDTO convertCriteria = new ExperienceBookingConvertCriteriaDTO();
		return(this.convertExperienceBookingToExperienceBookingDTO(experienceBooking,convertCriteria));
	}







}
