package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.HostProfile;





public interface HostProfileDAO extends GenericDAO<HostProfile, Integer> {
  
	List<HostProfile> findAll();
	






}


