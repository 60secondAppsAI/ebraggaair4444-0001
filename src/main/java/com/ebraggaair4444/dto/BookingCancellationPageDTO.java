package com.ebraggaair4444.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class BookingCancellationPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<BookingCancellationDTO> bookingCancellations;
}





