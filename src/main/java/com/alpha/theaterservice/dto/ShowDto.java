package com.alpha.theaterservice.dto;

import java.sql.Date;
import java.sql.Time;

public class ShowDto {

    private String title;
    private String description;
    private double duration;
    private String language;
    private int screenNo;
    private Date date;
    private Time time;
    private int seatCapacity;

    private int movieId;
    private int theaterId;

    public ShowDto() {
        super();
    }

    public ShowDto(String title, String description, double duration, String language, int screenNo, Date date,
			Time time, int seatCapacity, int movieId, int theaterId) {
		super();
		this.title = title;
		this.description = description;
		this.duration = duration;
		this.language = language;
		this.screenNo = screenNo;
		this.date = date;
		this.time = time;
		this.seatCapacity = seatCapacity;
		this.movieId = movieId;
		this.theaterId = theaterId;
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

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(int theaterId) {
        this.theaterId = theaterId;
    }

	public int getSeatCapacity() {
		return seatCapacity;
	}

	public void setSeatCapacity(int seatCapacity) {
		this.seatCapacity = seatCapacity;
	}
    
    
}