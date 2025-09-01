package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.SupportTicket;





public interface SupportTicketDAO extends GenericDAO<SupportTicket, Integer> {
  
	List<SupportTicket> findAll();
	






}


