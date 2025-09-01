package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.ExperienceBooking;





public interface ExperienceBookingDAO extends GenericDAO<ExperienceBooking, Integer> {
  
	List<ExperienceBooking> findAll();
	






}


