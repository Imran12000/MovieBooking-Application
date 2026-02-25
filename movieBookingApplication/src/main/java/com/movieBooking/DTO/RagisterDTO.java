package com.movieBooking.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class RagisterDTO {

	private String username;
	private String email;
	private String password;
	
}
