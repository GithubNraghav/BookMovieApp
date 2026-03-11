package com.movie.entity;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Movie 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long movieid;
	private String moviename;
	private String language;
	private String duration;
	private String releasedate;
	// have to add theater here // and in theater i have to add movie?? how to connect them 
	//add show in it , so that , one movie has how many shows (morning , evening night)
	@OneToMany(mappedBy="movie", cascade=CascadeType.ALL)    // inverse side // just holding relationship with show table/entity
	
	private List<AddShow> show;
	public Movie() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Movie(Long movieid, String moviename, String language, String duration, String releasedate,
			List<AddShow> show) {
		super();
		this.movieid = movieid;
		this.moviename = moviename;
		this.language = language;
		this.duration = duration;
		this.releasedate = releasedate;
		this.show = show;
	}
	public Long getMovieid() {
		return movieid;
	}
	public void setMovieid(Long movieid) {
		this.movieid = movieid;
	}
	public String getMoviename() {
		return moviename;
	}
	public void setMoviename(String moviename) {
		this.moviename = moviename;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public String getReleasedate() {
		return releasedate;
	}
	public void setReleasedate(String releasedate) {
		this.releasedate = releasedate;
	}
	public List<AddShow> getShow() {
		return show;
	}
	public void setShow(List<AddShow> show) {
		this.show = show;
	}
	
	@Override
	public String toString() {
	    return "Movie [movieid=" + movieid +
	            ", moviename=" + moviename +
	            ", language=" + language +
	            ", duration=" + duration +
	            ", releasedate=" + releasedate +
	            "]";
	}
	
	
	

}