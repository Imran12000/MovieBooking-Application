package com.movieBooking.entities;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.catalina.User;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Booking {
	
	private long id;
	private Integer nuberOfSeats;
	private LocalDateTime localDateTime;
	private Double price;
	
	private BookingStatus bookingstaues;
	
	
	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name="booking_seat_number")
	private List<String> seatnumber;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name= "user_id" , nullable = false)
	private User user;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "show_id" , nullable = false)
	private Show show;


	public BookingStatus getBookingstaues() {
		return bookingstaues;
	}


	public Integer getNuberOfSeats() {
		return nuberOfSeats;
	}


	public void setBookingstaues(BookingStatus bookingstaues) {
		this.bookingstaues = bookingstaues;
	}

	
	
}
