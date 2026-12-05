package com.alpha.theaterservice.dto;

import java.util.List;

public class OccupancyDto {

    private int showId;
    private String movieName;
    private String showStatus;
    private int totalSeats;
    private int bookedSeats;
    private int heldSeats;
    private int availableSeats;
    private double occupancyPercent;
    private double revenue;
    private List<CategoryOccupancyDto> categories;

    public OccupancyDto() { super(); }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getShowStatus() { return showStatus; }
    public void setShowStatus(String showStatus) { this.showStatus = showStatus; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(int bookedSeats) { this.bookedSeats = bookedSeats; }

    public int getHeldSeats() { return heldSeats; }
    public void setHeldSeats(int heldSeats) { this.heldSeats = heldSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public double getOccupancyPercent() { return occupancyPercent; }
    public void setOccupancyPercent(double occupancyPercent) { this.occupancyPercent = occupancyPercent; }

    public double getRevenue() { return revenue; }
    public void setRevenue(double revenue) { this.revenue = revenue; }

    public List<CategoryOccupancyDto> getCategories() { return categories; }
    public void setCategories(List<CategoryOccupancyDto> categories) { this.categories = categories; }
}