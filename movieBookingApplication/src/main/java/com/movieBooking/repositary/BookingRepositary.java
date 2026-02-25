package com.movieBooking.repositary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movieBooking.entities.Booking;
import com.movieBooking.entities.Show;

public interface BookingRepositary extends JpaRepository<Booking , Long>{

	Booking createBooking(Show show);

	 

	List<Booking> findByUserId(Long userid);
	List<Booking> findByShowId(Long showid);


}
