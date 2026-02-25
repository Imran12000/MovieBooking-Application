package com.movieBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.movieBooking.DTO.ShowDTO;
import com.movieBooking.entities.Show;
import com.movieBooking.repositary.ShowRepositary;
import com.movieBooking.services.ShowServices;

@RestController
@RequestMapping("/api/show")
public class ShowController {
	
	@Autowired
	private ShowServices showservices;
	
	@PostMapping("/createshow")
	public ResponseEntity<Show> createShow(@RequestBody ShowDTO showdto){
		
		return ResponseEntity.ok(showservices.createShow(showdto));
		
	}
	
	@GetMapping("/getAllshows")
	public ResponseEntity<List<Show>> getAllShow(){
		return ResponseEntity.ok(showservices.getAllShow());
	}
	
	
	@GetMapping("/getshowsByMovie/{id}")
	public ResponseEntity<List<Show>> getShowBymovie(@PathVariable Long id){
		return ResponseEntity.ok(showservices.getShowBymovie(id));
	}
	
	
	@GetMapping("/getshowsByTheater/{id}")
	public ResponseEntity<List<Show>> getShowByTheater(@PathVariable Long id){
		return ResponseEntity.ok(showservices.getShowBytheater(id));
	}
	
	@PutMapping("/updateshow/{id}")
	public ResponseEntity<Show> UpdateShow(@PathVariable Long id , @RequestBody ShowDTO showdto){
		 
		return ResponseEntity.ok(showservices.UpdateShow(id,showdto));
	}
	
	@DeleteMapping("deleteShow/{id}")
	public ResponseEntity<Void> deleteShow(@PathVariable Long id){
		
		showservices.deleteShow(id);
		
		return ResponseEntity.ok().build();
		
	}
	
	

}
