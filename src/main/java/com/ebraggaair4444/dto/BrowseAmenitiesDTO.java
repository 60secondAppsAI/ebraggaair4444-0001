package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAmenitiesDTO {

	private Integer ownerId;

	private Integer amenitiesId;

	private Integer amenitiesStatus;
	
	private Integer nextOrPrevious;
}

