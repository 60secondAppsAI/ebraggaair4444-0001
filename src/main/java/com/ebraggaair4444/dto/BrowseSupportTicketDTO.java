package com.ebraggaair4444.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseSupportTicketDTO {

	private Integer ownerId;

	private Integer supportTicketId;

	private Integer supportTicketStatus;
	
	private Integer nextOrPrevious;
}

