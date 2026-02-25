package com.movieBooking.DTO;

import java.time.LocalDateTime;

public class ShowDTO {
	
	private LocalDateTime localDateTime;
	private double price;
	private Long movieId;
	private Long theaterId;
	
	
	
	
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public double getPrice() {
		return price;
	}
	public Long getMovieId() {
		return movieId;
	}
	public Long getTheaterId() {
		return theaterId;
	}
	
	
	

}
