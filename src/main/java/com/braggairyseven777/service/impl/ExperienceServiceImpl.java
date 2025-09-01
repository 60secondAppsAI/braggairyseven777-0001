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
import com.braggairyseven777.dao.ExperienceDAO;
import com.braggairyseven777.domain.Experience;
import com.braggairyseven777.dto.ExperienceDTO;
import com.braggairyseven777.dto.ExperienceSearchDTO;
import com.braggairyseven777.dto.ExperiencePageDTO;
import com.braggairyseven777.dto.ExperienceConvertCriteriaDTO;
import com.braggairyseven777.dto.common.RequestDTO;
import com.braggairyseven777.dto.common.ResultDTO;
import com.braggairyseven777.service.ExperienceService;
import com.braggairyseven777.util.ControllerUtils;





@Service
public class ExperienceServiceImpl extends GenericServiceImpl<Experience, Integer> implements ExperienceService {

    private final static Logger logger = LoggerFactory.getLogger(ExperienceServiceImpl.class);

	@Autowired
	ExperienceDAO experienceDao;

	


	@Override
	public GenericDAO<Experience, Integer> getDAO() {
		return (GenericDAO<Experience, Integer>) experienceDao;
	}
	
	public List<Experience> findAll () {
		List<Experience> experiences = experienceDao.findAll();
		
		return experiences;	
		
	}

	public ResultDTO addExperience(ExperienceDTO experienceDTO, RequestDTO requestDTO) {

		Experience experience = new Experience();

		experience.setExperienceId(experienceDTO.getExperienceId());


		experience.setTitle(experienceDTO.getTitle());


		experience.setDuration(experienceDTO.getDuration());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		experience = experienceDao.save(experience);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Experience> getAllExperiences(Pageable pageable) {
		return experienceDao.findAll(pageable);
	}

	public Page<Experience> getAllExperiences(Specification<Experience> spec, Pageable pageable) {
		return experienceDao.findAll(spec, pageable);
	}

	public ResponseEntity<ExperiencePageDTO> getExperiences(ExperienceSearchDTO experienceSearchDTO) {
	
			Integer experienceId = experienceSearchDTO.getExperienceId(); 
 			String title = experienceSearchDTO.getTitle(); 
  			String sortBy = experienceSearchDTO.getSortBy();
			String sortOrder = experienceSearchDTO.getSortOrder();
			String searchQuery = experienceSearchDTO.getSearchQuery();
			Integer page = experienceSearchDTO.getPage();
			Integer size = experienceSearchDTO.getSize();

	        Specification<Experience> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, experienceId, "experienceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, title, "title"); 
			
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("title")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Experience> experiences = this.getAllExperiences(spec, pageable);
		
		//System.out.println(String.valueOf(experiences.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(experiences.getTotalPages()));
		
		List<Experience> experiencesList = experiences.getContent();
		
		ExperienceConvertCriteriaDTO convertCriteria = new ExperienceConvertCriteriaDTO();
		List<ExperienceDTO> experienceDTOs = this.convertExperiencesToExperienceDTOs(experiencesList,convertCriteria);
		
		ExperiencePageDTO experiencePageDTO = new ExperiencePageDTO();
		experiencePageDTO.setExperiences(experienceDTOs);
		experiencePageDTO.setTotalElements(experiences.getTotalElements());
		return ResponseEntity.ok(experiencePageDTO);
	}

	public List<ExperienceDTO> convertExperiencesToExperienceDTOs(List<Experience> experiences, ExperienceConvertCriteriaDTO convertCriteria) {
		
		List<ExperienceDTO> experienceDTOs = new ArrayList<ExperienceDTO>();
		
		for (Experience experience : experiences) {
			experienceDTOs.add(convertExperienceToExperienceDTO(experience,convertCriteria));
		}
		
		return experienceDTOs;

	}
	
	public ExperienceDTO convertExperienceToExperienceDTO(Experience experience, ExperienceConvertCriteriaDTO convertCriteria) {
		
		ExperienceDTO experienceDTO = new ExperienceDTO();
		
		experienceDTO.setExperienceId(experience.getExperienceId());

	
		experienceDTO.setTitle(experience.getTitle());

	
		experienceDTO.setDuration(experience.getDuration());

	

		
		return experienceDTO;
	}

	public ResultDTO updateExperience(ExperienceDTO experienceDTO, RequestDTO requestDTO) {
		
		Experience experience = experienceDao.getById(experienceDTO.getExperienceId());

		experience.setExperienceId(ControllerUtils.setValue(experience.getExperienceId(), experienceDTO.getExperienceId()));

		experience.setTitle(ControllerUtils.setValue(experience.getTitle(), experienceDTO.getTitle()));

		experience.setDuration(ControllerUtils.setValue(experience.getDuration(), experienceDTO.getDuration()));



        experience = experienceDao.save(experience);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ExperienceDTO getExperienceDTOById(Integer experienceId) {
	
		Experience experience = experienceDao.getById(experienceId);
			
		
		ExperienceConvertCriteriaDTO convertCriteria = new ExperienceConvertCriteriaDTO();
		return(this.convertExperienceToExperienceDTO(experience,convertCriteria));
	}







}
