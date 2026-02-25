package com.movieBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.movieBooking.DTO.TheaterDTO;
import com.movieBooking.entities.Theater;
import com.movieBooking.services.TheaterServices;

@RestController
@RequestMapping("/api/theater")
public class TheaterController {
	
	@Autowired
	private TheaterServices theaterservices;
	
	@PostMapping("/addtheater")
	//@PreAuthorize("hasRole(ADMIN")")
	public ResponseEntity<Theater> addTheater(@RequestBody TheaterDTO theaterDto){
		
		return ResponseEntity.ok(theaterservices.addTheater(theaterDto));
	}
	@PostMapping("/getTheaterByLocation")
	public ResponseEntity<List<Theater>> getTheaterByLocation(@RequestParam String location )
	{
		return ResponseEntity.ok(theaterservices.getTheaterByLocation(location));
		
	}
	
	@PutMapping("/updatetheater/{id}")
	//@PreAuthorize("hasRole(ADMIN")")
	public ResponseEntity<Theater> UpdateTheater(@PathVariable Long id, @RequestBody TheaterDTO theaterDto )
	{
		return ResponseEntity.ok(theaterservices.UpdateTheater(id,theaterDto));
		
	}
	
	@DeleteMapping("/deletetheater/{id}")
	public ResponseEntity<Void> DeleteTheater(@PathVariable Long id){
		 theaterservices.deletetheater(id);
	    
		 return ResponseEntity.ok().build();
	
	}
	
	
}
