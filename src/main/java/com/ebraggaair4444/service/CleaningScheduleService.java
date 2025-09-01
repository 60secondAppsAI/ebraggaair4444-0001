package com.ebraggaair4444.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair4444.domain.CleaningSchedule;
import com.ebraggaair4444.dto.CleaningScheduleDTO;
import com.ebraggaair4444.dto.CleaningScheduleSearchDTO;
import com.ebraggaair4444.dto.CleaningSchedulePageDTO;
import com.ebraggaair4444.dto.CleaningScheduleConvertCriteriaDTO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CleaningScheduleService extends GenericService<CleaningSchedule, Integer> {

	List<CleaningSchedule> findAll();

	ResultDTO addCleaningSchedule(CleaningScheduleDTO cleaningScheduleDTO, RequestDTO requestDTO);

	ResultDTO updateCleaningSchedule(CleaningScheduleDTO cleaningScheduleDTO, RequestDTO requestDTO);

    Page<CleaningSchedule> getAllCleaningSchedules(Pageable pageable);

    Page<CleaningSchedule> getAllCleaningSchedules(Specification<CleaningSchedule> spec, Pageable pageable);

	ResponseEntity<CleaningSchedulePageDTO> getCleaningSchedules(CleaningScheduleSearchDTO cleaningScheduleSearchDTO);
	
	List<CleaningScheduleDTO> convertCleaningSchedulesToCleaningScheduleDTOs(List<CleaningSchedule> cleaningSchedules, CleaningScheduleConvertCriteriaDTO convertCriteria);

	CleaningScheduleDTO getCleaningScheduleDTOById(Integer cleaningScheduleId);



	
}
