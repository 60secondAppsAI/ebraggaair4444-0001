package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowsePolicyDTO {

	private Integer ownerId;

	private Integer policyId;

	private Integer policyStatus;
	
	private Integer nextOrPrevious;
}

