package com.ebraggaair4444.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair4444.domain.HostVerification;
import com.ebraggaair4444.dto.HostVerificationDTO;
import com.ebraggaair4444.dto.HostVerificationSearchDTO;
import com.ebraggaair4444.dto.HostVerificationPageDTO;
import com.ebraggaair4444.dto.HostVerificationConvertCriteriaDTO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostVerificationService extends GenericService<HostVerification, Integer> {

	List<HostVerification> findAll();

	ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

    Page<HostVerification> getAllHostVerifications(Pageable pageable);

    Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable);

	ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO);
	
	List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria);

	HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId);



	
}
