package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.Experience;





public interface ExperienceDAO extends GenericDAO<Experience, Integer> {
  
	List<Experience> findAll();
	






}


