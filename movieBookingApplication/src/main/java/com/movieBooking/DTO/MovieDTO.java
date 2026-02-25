package com.movieBooking.DTO;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import lombok.Data;

 
@Data
public class MovieDTO {

	private String name;
	private String discription;
	private String genre;
	private Integer duration;
	private LocalDate releaseDate;
	private String language;
	public String getName() {
		return name;
	}
	public String getDiscription() {
		return discription;
	}
	public String getGenre() {
		return genre;
	}
	public Integer getDuration() {
		return duration;
	}
	public LocalDate getReleaseDate() {
		return releaseDate;
	}
	public String getLanguage() {
		return language;
	}
	 
	
}
