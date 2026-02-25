package com.movieBooking.repositary;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movieBooking.entities.Theater;

public interface TheaterRepositary extends JpaRepository<Theater, Long> {
	
	Optional<List<Theater>> findByLocation(String location);

}
