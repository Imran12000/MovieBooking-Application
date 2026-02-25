package com.movieBooking.repositary;

 import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movieBooking.entities.Movie;

public interface MovieRepositary extends JpaRepository<Movie, Long> {

public Optional<List<Movie>> findByGenre(String genre);

public Optional<List<Movie>> findByLanguage(String language);

public Optional<Movie> findByName(String title);

}
