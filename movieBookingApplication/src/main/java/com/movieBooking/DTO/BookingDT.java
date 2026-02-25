package com.movieBooking.DTO;

import java.time.LocalDateTime;
import java.util.List;

import com.movieBooking.entities.BookingStatus;

public class BookingDT {
	
	private Integer nuberOfSeats;
	private LocalDateTime localDateTime;
	private Double price;
	
	private BookingStatus bookingstaues;
	private List<String> seatnumber;

	
	private Long userId;
	private Long showId;
	public Integer getNuberOfSeats() {
		return nuberOfSeats;
	}
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public Double getPrice() {
		return price;
	}
	public BookingStatus getBookingstaues() {
		return bookingstaues;
	}
	public List<String> getSeatnumber() {
		return seatnumber;
	}
	public Long getUserId() {
		return userId;
	}
	public Long getShowId() {
		return showId;
	}
	
	

}
