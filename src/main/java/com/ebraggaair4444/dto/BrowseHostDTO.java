package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseHostDTO {

	private Integer ownerId;

	private Integer hostId;

	private Integer hostStatus;
	
	private Integer nextOrPrevious;
}

