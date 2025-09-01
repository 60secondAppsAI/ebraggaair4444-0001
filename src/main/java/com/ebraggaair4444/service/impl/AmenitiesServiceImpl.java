package com.ebraggaair4444.service.impl;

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
import com.ebraggaair4444.dao.GenericDAO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.service.impl.GenericServiceImpl;
import com.ebraggaair4444.dao.AmenitiesDAO;
import com.ebraggaair4444.domain.Amenities;
import com.ebraggaair4444.dto.AmenitiesDTO;
import com.ebraggaair4444.dto.AmenitiesSearchDTO;
import com.ebraggaair4444.dto.AmenitiesPageDTO;
import com.ebraggaair4444.dto.AmenitiesConvertCriteriaDTO;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import com.ebraggaair4444.service.AmenitiesService;
import com.ebraggaair4444.util.ControllerUtils;


@Service
public class AmenitiesServiceImpl extends GenericServiceImpl<Amenities, Integer> implements AmenitiesService {

    private final static Logger logger = LoggerFactory.getLogger(AmenitiesServiceImpl.class);

	@Autowired
	AmenitiesDAO amenitiesDao;

	

	@Override
	public GenericDAO<Amenities, Integer> getDAO() {
		return (GenericDAO<Amenities, Integer>) amenitiesDao;
	}
	
	public List<Amenities> findAll () {
		List<Amenities> amenitiess = amenitiesDao.findAll();
		
		return amenitiess;	
		
	}

	public ResultDTO addAmenities(AmenitiesDTO amenitiesDTO, RequestDTO requestDTO) {

		Amenities amenities = new Amenities();

		amenities.setAmenitiesId(amenitiesDTO.getAmenitiesId());

		amenities.setName(amenitiesDTO.getName());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		amenities = amenitiesDao.save(amenities);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Amenities> getAllAmenitiess(Pageable pageable) {
		return amenitiesDao.findAll(pageable);
	}

	public Page<Amenities> getAllAmenitiess(Specification<Amenities> spec, Pageable pageable) {
		return amenitiesDao.findAll(spec, pageable);
	}

	public ResponseEntity<AmenitiesPageDTO> getAmenitiess(AmenitiesSearchDTO amenitiesSearchDTO) {
	
			Integer amenitiesId = amenitiesSearchDTO.getAmenitiesId(); 
 			String name = amenitiesSearchDTO.getName(); 
 			String sortBy = amenitiesSearchDTO.getSortBy();
			String sortOrder = amenitiesSearchDTO.getSortOrder();
			String searchQuery = amenitiesSearchDTO.getSearchQuery();
			Integer page = amenitiesSearchDTO.getPage();
			Integer size = amenitiesSearchDTO.getSize();

	        Specification<Amenities> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, amenitiesId, "amenitiesId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Amenities> amenitiess = this.getAllAmenitiess(spec, pageable);
		
		//System.out.println(String.valueOf(amenitiess.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(amenitiess.getTotalPages()));
		
		List<Amenities> amenitiessList = amenitiess.getContent();
		
		AmenitiesConvertCriteriaDTO convertCriteria = new AmenitiesConvertCriteriaDTO();
		List<AmenitiesDTO> amenitiesDTOs = this.convertAmenitiessToAmenitiesDTOs(amenitiessList,convertCriteria);
		
		AmenitiesPageDTO amenitiesPageDTO = new AmenitiesPageDTO();
		amenitiesPageDTO.setAmenitiess(amenitiesDTOs);
		amenitiesPageDTO.setTotalElements(amenitiess.getTotalElements());
		return ResponseEntity.ok(amenitiesPageDTO);
	}

	public List<AmenitiesDTO> convertAmenitiessToAmenitiesDTOs(List<Amenities> amenitiess, AmenitiesConvertCriteriaDTO convertCriteria) {
		
		List<AmenitiesDTO> amenitiesDTOs = new ArrayList<AmenitiesDTO>();
		
		for (Amenities amenities : amenitiess) {
			amenitiesDTOs.add(convertAmenitiesToAmenitiesDTO(amenities,convertCriteria));
		}
		
		return amenitiesDTOs;

	}
	
	public AmenitiesDTO convertAmenitiesToAmenitiesDTO(Amenities amenities, AmenitiesConvertCriteriaDTO convertCriteria) {
		
		AmenitiesDTO amenitiesDTO = new AmenitiesDTO();

		amenitiesDTO.setAmenitiesId(amenities.getAmenitiesId());

		amenitiesDTO.setName(amenities.getName());
		
		return amenitiesDTO;
	}

	public ResultDTO updateAmenities(AmenitiesDTO amenitiesDTO, RequestDTO requestDTO) {
		
		Amenities amenities = amenitiesDao.getById(amenitiesDTO.getAmenitiesId());
		
		amenities.setAmenitiesId(ControllerUtils.setValue(amenities.getAmenitiesId(), amenitiesDTO.getAmenitiesId()));
		
		amenities.setName(ControllerUtils.setValue(amenities.getName(), amenitiesDTO.getName()));

        amenities = amenitiesDao.save(amenities);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AmenitiesDTO getAmenitiesDTOById(Integer amenitiesId) {
	
		Amenities amenities = amenitiesDao.getById(amenitiesId);
		
		AmenitiesConvertCriteriaDTO convertCriteria = new AmenitiesConvertCriteriaDTO();
		return(this.convertAmenitiesToAmenitiesDTO(amenities,convertCriteria));
	}

}
