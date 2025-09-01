package com.ebraggaair4444.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.ebraggaair4444.domain.Policy;
import com.ebraggaair4444.dto.PolicyDTO;
import com.ebraggaair4444.dto.PolicySearchDTO;
import com.ebraggaair4444.dto.PolicyPageDTO;
import com.ebraggaair4444.dto.PolicyConvertCriteriaDTO;
import com.ebraggaair4444.service.GenericService;
import com.ebraggaair4444.dto.common.RequestDTO;
import com.ebraggaair4444.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PolicyService extends GenericService<Policy, Integer> {

	List<Policy> findAll();

	ResultDTO addPolicy(PolicyDTO policyDTO, RequestDTO requestDTO);

	ResultDTO updatePolicy(PolicyDTO policyDTO, RequestDTO requestDTO);

    Page<Policy> getAllPolicys(Pageable pageable);

    Page<Policy> getAllPolicys(Specification<Policy> spec, Pageable pageable);

	ResponseEntity<PolicyPageDTO> getPolicys(PolicySearchDTO policySearchDTO);
	
	List<PolicyDTO> convertPolicysToPolicyDTOs(List<Policy> policys, PolicyConvertCriteriaDTO convertCriteria);

	PolicyDTO getPolicyDTOById(Integer policyId);



	
}
