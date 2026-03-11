package com.movie.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class AddShow 
{

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long showid;

	    @ManyToOne
	    @JsonIgnore
	    @JoinColumn(name="movieid")//fk
	   
	    private Movie movie;

	    @ManyToOne
	    @JsonIgnore
	    @JoinColumn(name="theaterid")// fk
	    private Theater theater;

	    private String showTime;

	    private Double price;

		public AddShow() {
			super();
			// TODO Auto-generated constructor stub
		}

		public AddShow(Long showid, Movie movie, Theater theater, String showTime, Double price) {
			super();
			this.showid = showid;
			this.movie = movie;
			this.theater = theater;
			this.showTime = showTime;
			this.price = price;
		}

		public Long getShowid() {
			return showid;
		}

		public void setShowid(Long showid) {
			this.showid = showid;
		}

		public Movie getMovie() {
			return movie;
		}

		public void setMovie(Movie movie) {
			this.movie = movie;
		}

		public Theater getTheater() {
			return theater;
		}

		public void setTheater(Theater theater) {
			this.theater = theater;
		}

		public String getShowTime() {
			return showTime;
		}

		public void setShowTime(String showTime) {
			this.showTime = showTime;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		@Override
		public String toString() {
			return "AddShow [showid=" + showid + ", showTime=" + showTime + ", price=" + price + "]";
		}

		

		
	
	
}
