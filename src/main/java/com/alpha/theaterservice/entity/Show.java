package com.alpha.theaterservice.entity;


import java.sql.Date;
import java.sql.Time;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;


@Entity
public class Show {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String title;
	private String description;
	private double duration;
	private String language;
	private int screenNo;
	private Date date;
	private Time time;
	private int seatCapacity;
	private String status;   // ACTIVE, CANCELLED, COMPLETED

	
	@ManyToOne
	private Movie movie;
	
	@ManyToOne
	private Theater theater;
	
	@OneToMany(mappedBy = "show", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore  
	private List<Seat> seats;
	

	public Show(String title, String description, double duration, String language, int screenNo, Date date, Time time,
			int seatCapacity, Movie movie, Theater theater, List<Seat> seats) {
		super();
		this.title = title;
		this.description = description;
		this.duration = duration;
		this.language = language;
		this.screenNo = screenNo;
		this.date = date;
		this.time = time;
		this.seatCapacity = seatCapacity;
		this.movie = movie;
		this.theater = theater;
		this.seats = seats;
	}

	public Show() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getDuration() {
		return duration;
	}

	public void setDuration(double duration) {
		this.duration = duration;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public int getScreenNo() {
		return screenNo;
	}

	public void setScreenNo(int screenNo) {
		this.screenNo = screenNo;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Time getTime() {
		return time;
	}

	public void setTime(Time time) {
		this.time = time;
	}

	public Theater getTheater() {
		return theater;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	public int getSeatCapacity() {
		return seatCapacity;
	}

	public void setSeatCapacity(int seatCapacity) {
		this.seatCapacity = seatCapacity;
	}

	public List<Seat> getSeats() {
		return seats;
	}

	public void setSeats(List<Seat> seats) {
		this.seats = seats;
	}
	
	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
}
