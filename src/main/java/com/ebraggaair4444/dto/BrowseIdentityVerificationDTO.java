package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseIdentityVerificationDTO {

	private Integer ownerId;

	private Integer identityVerificationId;

	private Integer identityVerificationStatus;
	
	private Integer nextOrPrevious;
}

