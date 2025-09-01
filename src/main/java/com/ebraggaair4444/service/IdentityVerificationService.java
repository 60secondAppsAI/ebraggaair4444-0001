package com.ebraggaair4444.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair4444.domain.IdentityVerification;
import com.ebraggaair4444.dto.IdentityVerificationDTO;
import com.ebraggaair4444.dto.IdentityVerificationSearchDTO;
import com.ebraggaair4444.dto.IdentityVerificationPageDTO;
import com.ebraggaair4444.dto.IdentityVerificationConvertCriteriaDTO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface IdentityVerificationService extends GenericService<IdentityVerification, Integer> {

	List<IdentityVerification> findAll();

	ResultDTO addIdentityVerification(IdentityVerificationDTO identityVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateIdentityVerification(IdentityVerificationDTO identityVerificationDTO, RequestDTO requestDTO);

    Page<IdentityVerification> getAllIdentityVerifications(Pageable pageable);

    Page<IdentityVerification> getAllIdentityVerifications(Specification<IdentityVerification> spec, Pageable pageable);

	ResponseEntity<IdentityVerificationPageDTO> getIdentityVerifications(IdentityVerificationSearchDTO identityVerificationSearchDTO);
	
	List<IdentityVerificationDTO> convertIdentityVerificationsToIdentityVerificationDTOs(List<IdentityVerification> identityVerifications, IdentityVerificationConvertCriteriaDTO convertCriteria);

	IdentityVerificationDTO getIdentityVerificationDTOById(Integer identityVerificationId);



	
}
