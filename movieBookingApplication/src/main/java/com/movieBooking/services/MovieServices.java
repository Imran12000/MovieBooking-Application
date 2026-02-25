package com.movieBooking.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movieBooking.DTO.MovieDTO;
import com.movieBooking.entities.Movie;
import com.movieBooking.repositary.MovieRepositary;

@Service
public class MovieServices {

	@Autowired
	private MovieRepositary movierepositary;
	public Movie addMovie(MovieDTO moviedto) {
		 
		Movie m1=new Movie();
		m1.setName(moviedto.getName());
		m1.setDiscription(moviedto.getDiscription());
		m1.setGenre(moviedto.getGenre());
		m1.setReleaseDate(moviedto.getReleaseDate());
		m1.setLanguage(moviedto.getLanguage());
		m1.setDuration(moviedto.getDuration());
	
		return movierepositary.save(m1);
		
	}
	public List<Movie> getAllMovie() {
		 
		return movierepositary.findAll();
	}
	
	
	public  List<Movie> getMovieByGenre(String genre) {
 		Optional<List<Movie>> listOfBoxMovie= movierepositary.findByGenre(genre);
	
	if(listOfBoxMovie.isPresent()) {
		return listOfBoxMovie.get();
	}
	else 
		throw new RuntimeException("No movie is genre "+ genre );	
	}
	
	
	public  List<Movie> getMovieByLanguage(String language) {
 		Optional<List<Movie>> listOfBoxMovie= movierepositary.findByLanguage(language);
	
	if(listOfBoxMovie.isPresent()) {
		return listOfBoxMovie.get();
	}
	else 
		throw new RuntimeException("No movie is og language "+ language );	}
	
	
	
	public Movie getMovieByTitle(String title) {
 		 Optional<Movie> movieBox=movierepositary.findByName(title);
 		 
 		 if(movieBox.isPresent()) {
 			 return movieBox.get();
 		 }
 		 else
 			 throw new RuntimeException("No movie found this title "+ title);
	}
	public Movie getMovieUpdate(Long id, MovieDTO moviedto) {
		
		Movie m1 = movierepositary.findById(id).orElseThrow(()-> new RuntimeException("No movie found in this  id "+ id));
		
		m1.setName(moviedto.getName());
		m1.setDiscription(moviedto.getDiscription());
		m1.setGenre(moviedto.getGenre());
		m1.setReleaseDate(moviedto.getReleaseDate());
		m1.setLanguage(moviedto.getLanguage());
		m1.setDuration(moviedto.getDuration());
		return movierepositary.save(m1);
	}
	public void deleteMovie(Long id) {
       
		movierepositary.deleteById(id);
	}
	
	
	
	

}
