package com.movieBooking.entities;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.ManyToAny;
import org.hibernate.sql.ast.tree.from.MappedByTableGroup;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="show")
public class Show {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private LocalDateTime localDateTime;
	private double price;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="movie_id", nullable = false)
	private Movie movie;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="theater_id", nullable = false)
	private Theater theater;
	
	@OneToMany(mappedBy ="show", fetch = FetchType.LAZY )
	private List<Booking> bookings;

	public void setId(Long id) {
		this.id = id;
	}

	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	public List<Booking> getBookings() {
		return bookings;
		
		
	}

	public Long getId() {
		return id;
	}

	 
	
	
	

}
