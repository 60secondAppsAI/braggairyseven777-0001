package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.CityGuide;





public interface CityGuideDAO extends GenericDAO<CityGuide, Integer> {
  
	List<CityGuide> findAll();
	






}


