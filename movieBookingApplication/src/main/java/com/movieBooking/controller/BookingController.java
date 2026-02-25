package com.movieBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.movieBooking.DTO.BookingDT;
import com.movieBooking.entities.Booking;
import com.movieBooking.entities.BookingStatus;
import com.movieBooking.services.BookingServices;

@RestController

@RequestMapping("/api/booking")
public class BookingController {
	
	@Autowired
	private BookingServices bookingservices;

	@PostMapping("/createBooking")
	public ResponseEntity<Booking> createBooking(@RequestBody BookingDT bookingdto){
		
		return ResponseEntity.ok(bookingservices.createBooking(bookingdto));
	}
	
	@GetMapping("/getuserBooking/{id}")
	public ResponseEntity<List<Booking>> getUserBooking(@PathVariable Long id){
		return ResponseEntity.ok(bookingservices.getUserBooking(id));
	}
	
	@GetMapping("/getShowBooking/{id}")
	public ResponseEntity<List<Booking>> getShowBooking(@PathVariable Long id){
		return ResponseEntity.ok(bookingservices.getShowBooking(id));
	}
	
	@PutMapping("/confirmBooking/{id}")
	public ResponseEntity<Booking> confirmBooking(@PathVariable Long id){
		
		return ResponseEntity.ok(bookingservices.confirmBookink(id));
	}
	
//	@PutMapping("{id}/concel")
//	public ResponseEntity<Booking> concelBooking(@PathVariable Long id){
//		
//		return ResponseEntity.ok(bookingservices.concelBookink(id));
//	}
//	
//	@GetMapping("/getbookingByStatus/{bookingStatus}")
//	public ResponseEntity<List<Booking>> getBookingStatus(@PathVariable BookingStatus bookinstatus){
//		
//		return ResponseEntity.ok(bookingservices.getBookingStaus(bookinstatus));
//	}
	
	
}
