package com.movieBooking.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movieBooking.DTO.TheaterDTO;
import com.movieBooking.entities.Theater;
import com.movieBooking.repositary.TheaterRepositary;

@Service
public class TheaterServices {
	
	@Autowired
	private TheaterRepositary theaterRepositary;

	public Theater addTheater(TheaterDTO theaterdto) {
		
		Theater  t1=new Theater();
		
		t1.setTheaterName(theaterdto.getTheaterName());
		t1.setTheaterLocation(theaterdto.getTheaterLocation());
		t1.setTheaterCapacity(theaterdto.getTheaterCapacity());
		t1.setTheaterScreenType(theaterdto.getTheaterScreenType());
		
		return theaterRepositary.save(t1);
	}
	
	
	public List<Theater> getTheaterByLocation(String location){
		
		  Optional<List<Theater>> theaterBox=theaterRepositary.findByLocation(location);
		  	
		  if(theaterBox.isPresent()) {
			  return theaterBox.get();
		  }
		  
		  else throw new RuntimeException("not  found theater "+ location); 
	
	}


	public Theater UpdateTheater(Long id, TheaterDTO theaterdto) {
		
		Theater t1 = theaterRepositary.findById(id)
				.orElseThrow(()-> new RuntimeException("theater no foung this id" + id));
		
		t1.setTheaterName(theaterdto.getTheaterName());
		t1.setTheaterLocation(theaterdto.getTheaterLocation());
		t1.setTheaterCapacity(theaterdto.getTheaterCapacity());
		t1.setTheaterScreenType(theaterdto.getTheaterScreenType());
		
		return theaterRepositary.save(t1);
		
		
 	}
	
	public void deletetheater(Long id) {
		theaterRepositary.deleteById(id);
	}
	
}
