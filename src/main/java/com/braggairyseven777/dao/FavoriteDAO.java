package com.braggairyseven777.dao;

import java.util.List;

import com.braggairyseven777.dao.GenericDAO;
import com.braggairyseven777.domain.Favorite;





public interface FavoriteDAO extends GenericDAO<Favorite, Integer> {
  
	List<Favorite> findAll();
	






}


