package com.movieBooking.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.movieBooking.DTO.MovieDTO;
import com.movieBooking.entities.Movie;
import com.movieBooking.services.MovieServices;

@RestController
@RequestMapping("/api/movies")
public class MovieControler {
	
	@Autowired
	 private MovieServices movieservices;
	
    @PostMapping("/addmovie")

	public ResponseEntity<Movie> addMovie(@RequestBody MovieDTO moviedto){
		
		return ResponseEntity.ok(movieservices.addMovie(moviedto));
	}
    
    @GetMapping("/getAllMovie")
    public ResponseEntity<List<Movie>> getAllMovie(){
    	
    	return ResponseEntity.ok(movieservices.getAllMovie());
    }
    
    @GetMapping("/getMovieByGenre")
    public ResponseEntity<List<Movie>> getMovieByGenre(@RequestParam String genre){
    	
    	return ResponseEntity.ok(movieservices.getMovieByGenre(genre));
    }
    
    @GetMapping("/getMovieByLanguage")
    public ResponseEntity<List<Movie>> getMovieByLanguage(@RequestParam String language){
    	
    	return ResponseEntity.ok(movieservices.getMovieByLanguage(language));
    }
    
    
    @GetMapping("/getMovieByTitle")
    public ResponseEntity<Movie> getMovieByTitle(@RequestParam String title){
    	
    	return ResponseEntity.ok(movieservices.getMovieByTitle(title));
    }
    
    @PutMapping("/getMovieUpdate/{id}")
    public ResponseEntity<Movie> getMovieUpdate(@RequestParam Long id, @RequestBody MovieDTO moviedto){
    	
    	return ResponseEntity.ok(movieservices.getMovieUpdate(id,moviedto));
    }
    
    
    @DeleteMapping("/deleteMovie/{id}")
    public ResponseEntity<List<Void>> deleteMovie(@RequestParam Long id){
    	
    	movieservices.deleteMovie(id);
    	
    	return ResponseEntity.ok().build();
    }

}
