package com.ebraggaair4444.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair4444.domain.Amenities;
import com.ebraggaair4444.dto.AmenitiesDTO;
import com.ebraggaair4444.dto.AmenitiesSearchDTO;
import com.ebraggaair4444.dto.AmenitiesPageDTO;
import com.ebraggaair4444.dto.AmenitiesConvertCriteriaDTO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AmenitiesService extends GenericService<Amenities, Integer> {

	List<Amenities> findAll();

	ResultDTO addAmenities(AmenitiesDTO amenitiesDTO, RequestDTO requestDTO);

	ResultDTO updateAmenities(AmenitiesDTO amenitiesDTO, RequestDTO requestDTO);

    Page<Amenities> getAllAmenitiess(Pageable pageable);

    Page<Amenities> getAllAmenitiess(Specification<Amenities> spec, Pageable pageable);

	ResponseEntity<AmenitiesPageDTO> getAmenitiess(AmenitiesSearchDTO amenitiesSearchDTO);
	
	List<AmenitiesDTO> convertAmenitiessToAmenitiesDTOs(List<Amenities> amenitiess, AmenitiesConvertCriteriaDTO convertCriteria);

	AmenitiesDTO getAmenitiesDTOById(Integer amenitiesId);



	
}
