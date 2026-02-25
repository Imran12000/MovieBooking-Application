package com.movieBooking.entities;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.annotations.DialectOverride.GeneratedColumns;
import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain.Strategy;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
 @Data
@Table(name="movie")
public class Movie {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String discription;
	private String genre;
	private Integer duration;
	private LocalDate releaseDate;
	private String language;
	
	@OneToMany(mappedBy = "movie" , fetch = FetchType.LAZY )
    private List<Show> show;

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDiscription(String discription) {
		this.discription = discription;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public void setDuration(Integer duration) {
		this.duration = duration;
	}

	public void setReleaseDate(LocalDate releaseDate) {
		this.releaseDate = releaseDate;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public void setShow(List<Show> show) {
		this.show = show;
	}

	 
}
