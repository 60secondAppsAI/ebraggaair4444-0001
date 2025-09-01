package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseBookingCancellationDTO {

	private Integer ownerId;

	private Integer bookingCancellationId;

	private Integer bookingCancellationStatus;
	
	private Integer nextOrPrevious;
}

