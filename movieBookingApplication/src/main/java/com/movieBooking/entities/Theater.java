package com.movieBooking.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Theater {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String theaterName;
	private String theaterLocation;
	private String theaterCapacity;
	private String theaterScreenType;
	
	@OneToMany(mappedBy = "theater", fetch = FetchType.LAZY)
	private List<Show> show;

	public void setId(Long id) {
		this.id = id;
	}

	public void setTheaterName(String theaterName) {
		this.theaterName = theaterName;
	}

	public void setTheaterLocation(String theaterLocation) {
		this.theaterLocation = theaterLocation;
	}

	public void setTheaterCapacity(String theaterCapacity) {
		this.theaterCapacity = theaterCapacity;
	}

	public void setTheaterScreenType(String theaterScreenType) {
		this.theaterScreenType = theaterScreenType;
	}

	public void setShow(List<Show> show) {
		this.show = show;
	}
	
	
	

}
