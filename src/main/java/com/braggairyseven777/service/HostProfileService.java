package com.braggairyseven777.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairyseven777.domain.HostProfile;
import com.braggairyseven777.dto.HostProfileDTO;
import com.braggairyseven777.dto.HostProfileSearchDTO;
import com.braggairyseven777.dto.HostProfilePageDTO;
import com.braggairyseven777.dto.HostProfileConvertCriteriaDTO;
import com.braggairyseven777.service.GenericService;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostProfileService extends GenericService<HostProfile, Integer> {

	List<HostProfile> findAll();

	ResultDTO addHostProfile(HostProfileDTO hostProfileDTO, RequestDTO requestDTO);

	ResultDTO updateHostProfile(HostProfileDTO hostProfileDTO, RequestDTO requestDTO);

    Page<HostProfile> getAllHostProfiles(Pageable pageable);

    Page<HostProfile> getAllHostProfiles(Specification<HostProfile> spec, Pageable pageable);

	ResponseEntity<HostProfilePageDTO> getHostProfiles(HostProfileSearchDTO hostProfileSearchDTO);
	
	List<HostProfileDTO> convertHostProfilesToHostProfileDTOs(List<HostProfile> hostProfiles, HostProfileConvertCriteriaDTO convertCriteria);

	HostProfileDTO getHostProfileDTOById(Integer hostProfileId);







}





