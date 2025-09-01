package com.ebraggaair4444.dao;

import java.util.List;
import java.util.Date;

import com.ebraggaair4444.dao.GenericDAO;
import com.ebraggaair4444.domain.Amenities;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface AmenitiesDAO extends GenericDAO<Amenities, Integer> {
  
	List<Amenities> findAll();
	


}

