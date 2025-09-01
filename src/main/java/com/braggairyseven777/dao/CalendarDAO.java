package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.Calendar;





public interface CalendarDAO extends GenericDAO<Calendar, Integer> {
  
	List<Calendar> findAll();
	






}


