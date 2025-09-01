package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCleaningScheduleDTO {

	private Integer ownerId;

	private Integer cleaningScheduleId;

	private Integer cleaningScheduleStatus;
	
	private Integer nextOrPrevious;
}

