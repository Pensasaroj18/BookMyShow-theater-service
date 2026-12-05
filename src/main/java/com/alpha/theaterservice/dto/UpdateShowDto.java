package com.alpha.theaterservice.dto;

import java.sql.Date;
import java.sql.Time;

public class UpdateShowDto {

    private int id;
    private String title;
    private String description;
    private double duration;
    private String language;
    private int screenNo;
    private Date date;
    private Time time;
	
	public UpdateShowDto(int id, String title, String description, double duration, String language, int screenNo,
			Date date, Time time) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.duration = duration;
		this.language = language;
		this.screenNo = screenNo;
		this.date = date;
		this.time = time;
	}
	public UpdateShowDto() {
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
    
    

    
}