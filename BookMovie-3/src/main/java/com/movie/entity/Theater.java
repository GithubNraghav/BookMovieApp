package com.movie.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Theater {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long theaterid;

	    private String name;
	    private String location;
	    private Integer totalSeats;
	    
	    @OneToMany(mappedBy="theater", cascade=CascadeType.ALL)  
	    private List<AddShow> show;

		public Theater() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Theater(Long theaterid, String name, String location, Integer totalSeats, List<AddShow> show) {
			super();
			this.theaterid = theaterid;
			this.name = name;
			this.location = location;
			this.totalSeats = totalSeats;
			this.show = show;
		}

		public Long getTheaterid() {
			return theaterid;
		}

		public void setTheaterid(Long theaterid) {
			this.theaterid = theaterid;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getLocation() {
			return location;
		}

		public void setLocation(String location) {
			this.location = location;
		}

		public Integer getTotalSeats() {
			return totalSeats;
		}

		public void setTotalSeats(Integer totalSeats) {
			this.totalSeats = totalSeats;
		}

		public List<AddShow> getShow() {
			return show;
		}

		public void setShow(List<AddShow> show) {
			this.show = show;
		}

		@Override
		public String toString() {
			return "Theater [theaterid=" + theaterid + ", name=" + name + ", location=" + location + ", totalSeats="
					+ totalSeats + ", show=" + show + "]";
		}

		
	    
	    

		

		
}
