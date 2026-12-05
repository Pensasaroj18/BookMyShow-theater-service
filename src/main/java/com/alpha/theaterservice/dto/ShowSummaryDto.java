package com.alpha.theaterservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ShowSummaryDto {

    private int showId;
    private String title;
    private String movieName;
    private String language;
    private int screenNo;
    private LocalDate date;
    private LocalTime time;
    private int seatCapacity;
    private String status;

    public ShowSummaryDto() { super(); }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public int getScreenNo() { return screenNo; }
    public void setScreenNo(int screenNo) { this.screenNo = screenNo; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }

    public int getSeatCapacity() { return seatCapacity; }
    public void setSeatCapacity(int seatCapacity) { this.seatCapacity = seatCapacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}