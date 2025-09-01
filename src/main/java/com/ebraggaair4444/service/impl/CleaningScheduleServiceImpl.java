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
import com.ebraggaair4444.dao.CleaningScheduleDAO;
import com.ebraggaair4444.domain.CleaningSchedule;
import com.ebraggaair4444.dto.CleaningScheduleDTO;
import com.ebraggaair4444.dto.CleaningScheduleSearchDTO;
import com.ebraggaair4444.dto.CleaningSchedulePageDTO;
import com.ebraggaair4444.dto.CleaningScheduleConvertCriteriaDTO;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import com.ebraggaair4444.service.CleaningScheduleService;
import com.ebraggaair4444.util.ControllerUtils;


@Service
public class CleaningScheduleServiceImpl extends GenericServiceImpl<CleaningSchedule, Integer> implements CleaningScheduleService {

    private final static Logger logger = LoggerFactory.getLogger(CleaningScheduleServiceImpl.class);

	@Autowired
	CleaningScheduleDAO cleaningScheduleDao;

	

	@Override
	public GenericDAO<CleaningSchedule, Integer> getDAO() {
		return (GenericDAO<CleaningSchedule, Integer>) cleaningScheduleDao;
	}
	
	public List<CleaningSchedule> findAll () {
		List<CleaningSchedule> cleaningSchedules = cleaningScheduleDao.findAll();
		
		return cleaningSchedules;	
		
	}

	public ResultDTO addCleaningSchedule(CleaningScheduleDTO cleaningScheduleDTO, RequestDTO requestDTO) {

		CleaningSchedule cleaningSchedule = new CleaningSchedule();

		cleaningSchedule.setCleaningScheduleId(cleaningScheduleDTO.getCleaningScheduleId());

		cleaningSchedule.setDateScheduled(cleaningScheduleDTO.getDateScheduled());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		cleaningSchedule = cleaningScheduleDao.save(cleaningSchedule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CleaningSchedule> getAllCleaningSchedules(Pageable pageable) {
		return cleaningScheduleDao.findAll(pageable);
	}

	public Page<CleaningSchedule> getAllCleaningSchedules(Specification<CleaningSchedule> spec, Pageable pageable) {
		return cleaningScheduleDao.findAll(spec, pageable);
	}

	public ResponseEntity<CleaningSchedulePageDTO> getCleaningSchedules(CleaningScheduleSearchDTO cleaningScheduleSearchDTO) {
	
			Integer cleaningScheduleId = cleaningScheduleSearchDTO.getCleaningScheduleId(); 
 			Date dateScheduled = cleaningScheduleSearchDTO.getDateScheduled();
 			String sortBy = cleaningScheduleSearchDTO.getSortBy();
			String sortOrder = cleaningScheduleSearchDTO.getSortOrder();
			String searchQuery = cleaningScheduleSearchDTO.getSearchQuery();
			Integer page = cleaningScheduleSearchDTO.getPage();
			Integer size = cleaningScheduleSearchDTO.getSize();

	        Specification<CleaningSchedule> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, cleaningScheduleId, "cleaningScheduleId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, dateScheduled, "dateScheduled");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<CleaningSchedule> cleaningSchedules = this.getAllCleaningSchedules(spec, pageable);
		
		//System.out.println(String.valueOf(cleaningSchedules.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(cleaningSchedules.getTotalPages()));
		
		List<CleaningSchedule> cleaningSchedulesList = cleaningSchedules.getContent();
		
		CleaningScheduleConvertCriteriaDTO convertCriteria = new CleaningScheduleConvertCriteriaDTO();
		List<CleaningScheduleDTO> cleaningScheduleDTOs = this.convertCleaningSchedulesToCleaningScheduleDTOs(cleaningSchedulesList,convertCriteria);
		
		CleaningSchedulePageDTO cleaningSchedulePageDTO = new CleaningSchedulePageDTO();
		cleaningSchedulePageDTO.setCleaningSchedules(cleaningScheduleDTOs);
		cleaningSchedulePageDTO.setTotalElements(cleaningSchedules.getTotalElements());
		return ResponseEntity.ok(cleaningSchedulePageDTO);
	}

	public List<CleaningScheduleDTO> convertCleaningSchedulesToCleaningScheduleDTOs(List<CleaningSchedule> cleaningSchedules, CleaningScheduleConvertCriteriaDTO convertCriteria) {
		
		List<CleaningScheduleDTO> cleaningScheduleDTOs = new ArrayList<CleaningScheduleDTO>();
		
		for (CleaningSchedule cleaningSchedule : cleaningSchedules) {
			cleaningScheduleDTOs.add(convertCleaningScheduleToCleaningScheduleDTO(cleaningSchedule,convertCriteria));
		}
		
		return cleaningScheduleDTOs;

	}
	
	public CleaningScheduleDTO convertCleaningScheduleToCleaningScheduleDTO(CleaningSchedule cleaningSchedule, CleaningScheduleConvertCriteriaDTO convertCriteria) {
		
		CleaningScheduleDTO cleaningScheduleDTO = new CleaningScheduleDTO();

		cleaningScheduleDTO.setCleaningScheduleId(cleaningSchedule.getCleaningScheduleId());

		cleaningScheduleDTO.setDateScheduled(cleaningSchedule.getDateScheduled());
		
		return cleaningScheduleDTO;
	}

	public ResultDTO updateCleaningSchedule(CleaningScheduleDTO cleaningScheduleDTO, RequestDTO requestDTO) {
		
		CleaningSchedule cleaningSchedule = cleaningScheduleDao.getById(cleaningScheduleDTO.getCleaningScheduleId());
		
		cleaningSchedule.setCleaningScheduleId(ControllerUtils.setValue(cleaningSchedule.getCleaningScheduleId(), cleaningScheduleDTO.getCleaningScheduleId()));
		
		cleaningSchedule.setDateScheduled(ControllerUtils.setValue(cleaningSchedule.getDateScheduled(), cleaningScheduleDTO.getDateScheduled()));

        cleaningSchedule = cleaningScheduleDao.save(cleaningSchedule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CleaningScheduleDTO getCleaningScheduleDTOById(Integer cleaningScheduleId) {
	
		CleaningSchedule cleaningSchedule = cleaningScheduleDao.getById(cleaningScheduleId);
		
		CleaningScheduleConvertCriteriaDTO convertCriteria = new CleaningScheduleConvertCriteriaDTO();
		return(this.convertCleaningScheduleToCleaningScheduleDTO(cleaningSchedule,convertCriteria));
	}

}
