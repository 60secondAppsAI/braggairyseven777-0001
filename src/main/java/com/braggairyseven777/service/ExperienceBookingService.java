package com.braggairyseven777.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairyseven777.domain.ExperienceBooking;
import com.braggairyseven777.dto.ExperienceBookingDTO;
import com.braggairyseven777.dto.ExperienceBookingSearchDTO;
import com.braggairyseven777.dto.ExperienceBookingPageDTO;
import com.braggairyseven777.dto.ExperienceBookingConvertCriteriaDTO;
import com.braggairyseven777.service.GenericService;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ExperienceBookingService extends GenericService<ExperienceBooking, Integer> {

	List<ExperienceBooking> findAll();

	ResultDTO addExperienceBooking(ExperienceBookingDTO experienceBookingDTO, RequestDTO requestDTO);

	ResultDTO updateExperienceBooking(ExperienceBookingDTO experienceBookingDTO, RequestDTO requestDTO);

    Page<ExperienceBooking> getAllExperienceBookings(Pageable pageable);

    Page<ExperienceBooking> getAllExperienceBookings(Specification<ExperienceBooking> spec, Pageable pageable);

	ResponseEntity<ExperienceBookingPageDTO> getExperienceBookings(ExperienceBookingSearchDTO experienceBookingSearchDTO);
	
	List<ExperienceBookingDTO> convertExperienceBookingsToExperienceBookingDTOs(List<ExperienceBooking> experienceBookings, ExperienceBookingConvertCriteriaDTO convertCriteria);

	ExperienceBookingDTO getExperienceBookingDTOById(Integer experienceBookingId);







}





