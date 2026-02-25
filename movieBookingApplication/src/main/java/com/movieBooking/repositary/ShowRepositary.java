package com.movieBooking.repositary;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movieBooking.entities.Show;

public interface ShowRepositary extends JpaRepository<Show, Long>{

	Optional<List<Show>> findByMovieId(Long movieid);

	Optional<List<Show>> findByTheaterId(Long theaterid);

}
