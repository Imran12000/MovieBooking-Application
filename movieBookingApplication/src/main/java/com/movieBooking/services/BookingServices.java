package com.movieBooking.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.movieBooking.DTO.BookingDT;
import com.movieBooking.entities.Booking;
import com.movieBooking.entities.BookingStatus;
import com.movieBooking.entities.Show;
import com.movieBooking.repositary.BookingRepositary;
import com.movieBooking.repositary.ShowRepositary;

public class BookingServices {
	
	@Autowired
	private BookingRepositary bookingrepositary;
	
	@Autowired
	private ShowRepositary showrepositary;

	public Booking createBooking(BookingDT bookingdto) {
		   
		 Show show= showrepositary.findById(bookingdto.getShowId())
		.orElseThrow(()-> new RuntimeException("show not found"));
		
//	    if(isSeatAvilable(show.getId(), bookingdto.getNuberOfSeats())) {
//			  new RuntimeException("show not found");
			  
			  return bookingrepositary.createBooking(show);

	    }
 	//}

	public List<Booking> getUserBooking(Long userid) {
		 
		return bookingrepositary.findByUserId(userid);
	}

	public List<Booking> getShowBooking(Long showid) {
		 
		return bookingrepositary.findByShowId(showid);
	}

	public Booking confirmBookink(Long bookingid) {
		 
		Booking booking=bookingrepositary.findById(bookingid)
		.orElseThrow(()-> new RuntimeException("show not found"));
		
		if(booking.getBookingstaues() != BookingStatus.PANDING) {
			new RuntimeException("show not found");
		}
		
		booking.setBookingstaues(BookingStatus.CONFIRMED);
		return bookingrepositary.save(booking);

	}

//	public Booking concelBookink(Long id) {
// 		return null;
//	}
	
//	public boolean isSeatAvilable(Long showid, Integer numberOfSheat) {
//		Show show=showrepositary.findById(showid).
//				orElseThrow(()-> new RuntimeException("show not found"));
//		
//		
//		int bookseat=show.getBookings().stream().filter(booking ->booking.getBookingstaues() != BookingStatus.CANCELLED)
//				.mapToInt(Booking::getNuberOfSeats)
//				.sum();}
	
	
	
	

}
