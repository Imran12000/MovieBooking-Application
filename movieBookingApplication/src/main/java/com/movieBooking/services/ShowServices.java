package com.movieBooking.services;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.apache.catalina.startup.ListenerCreateRule.OptionalListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.movieBooking.DTO.ShowDTO;
import com.movieBooking.entities.Booking;
import com.movieBooking.entities.Movie;
import com.movieBooking.entities.Show;
import com.movieBooking.entities.Theater;
import com.movieBooking.repositary.MovieRepositary;
import com.movieBooking.repositary.ShowRepositary;
import com.movieBooking.repositary.TheaterRepositary;

@Service
public class ShowServices {
	
	@Autowired
	private ShowRepositary showrepositary;
	
	@Autowired
	private MovieRepositary movierepositary;
	
	@Autowired
	private TheaterRepositary theaterrepositary;
	
	public Show createShow(ShowDTO showdto) {
		
		Movie m1=movierepositary.findById(showdto.getMovieId())
				.orElseThrow(()-> new RuntimeException("Movie not found"+showdto.getMovieId()));
	
        Theater t1=theaterrepositary.findById(showdto.getTheaterId())
				.orElseThrow(()-> new RuntimeException("Movie not theatyer"+showdto.getTheaterId()));

	    Show s1=new Show();
	    s1.setLocalDateTime(showdto.getLocalDateTime());
	    s1.setPrice(showdto.getPrice());
	    s1.setMovie(m1);
	    s1.setTheater(t1);
	    
	    return showrepositary.save(s1);
	}

	public List<Show> getAllShow() {
		 
		return showrepositary.findAll();
	}

	public List<Show> getShowBymovie(Long movieid) {
		 
		Optional<List<Show>> showlistBox=showrepositary.findByMovieId(movieid);
		
		if(showlistBox.isPresent()) {
			return showlistBox.get();
		}
		else throw new RuntimeException("show not avilable");
	
	}

	public List<Show> getShowBytheater(Long theaterid) {
Optional<List<Show>> showlistBox=showrepositary.findByTheaterId(theaterid);
		
		if(showlistBox.isPresent()) {
			return showlistBox.get();
		}
		else throw new RuntimeException("show not avilable");
	}

	public Show UpdateShow(Long id, ShowDTO showdto) {
		 
		 Show s1 = showrepositary.findById(id).orElseThrow(() -> new RuntimeException("No avilab;le in the feild "+ id));
		 
		 Movie m1=movierepositary.findById(showdto.getMovieId())
					.orElseThrow(()-> new RuntimeException("Movie not found"+showdto.getMovieId()));
		
	        Theater t1=theaterrepositary.findById(showdto.getTheaterId())
					.orElseThrow(()-> new RuntimeException("Movie not theatyer"+showdto.getTheaterId()));
	        	
	        s1.setLocalDateTime(showdto.getLocalDateTime());
		    s1.setPrice(showdto.getPrice());
		    s1.setMovie(m1);
		    s1.setTheater(t1);
		    
		    return showrepositary.save(s1);
		 
		 
	}

	public void deleteShow(Long id) {

      if(!showrepositary.existsById(id)) {
      
		  new RuntimeException("No show avilable for id "+ id );

      }
      List<Booking> booking =showrepositary.findById(id).get().getBookings();
      
      if(booking.isEmpty()) {
	   new RuntimeException("cont delete booking");

      }
      showrepositary.deleteById(id);
	}
	
	
	
	

}
