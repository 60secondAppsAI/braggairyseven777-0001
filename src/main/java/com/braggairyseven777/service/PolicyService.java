package com.braggairyseven777.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairyseven777.domain.Policy;
import com.braggairyseven777.dto.PolicyDTO;
import com.braggairyseven777.dto.PolicySearchDTO;
import com.braggairyseven777.dto.PolicyPageDTO;
import com.braggairyseven777.dto.PolicyConvertCriteriaDTO;
import com.braggairyseven777.service.GenericService;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PolicyService extends GenericService<Policy, Integer> {

	List<Policy> findAll();

	ResultDTO addPolicy(PolicyDTO policyDTO, RequestDTO requestDTO);

	ResultDTO updatePolicy(PolicyDTO policyDTO, RequestDTO requestDTO);

    Page<Policy> getAllPolicys(Pageable pageable);

    Page<Policy> getAllPolicys(Specification<Policy> spec, Pageable pageable);

	ResponseEntity<PolicyPageDTO> getPolicys(PolicySearchDTO policySearchDTO);
	
	List<PolicyDTO> convertPolicysToPolicyDTOs(List<Policy> policys, PolicyConvertCriteriaDTO convertCriteria);

	PolicyDTO getPolicyDTOById(Integer policyId);







}





