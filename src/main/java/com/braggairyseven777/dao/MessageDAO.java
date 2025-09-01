package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.Message;





public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	






}


