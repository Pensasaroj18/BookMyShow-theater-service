package com.alpha.theaterservice.dto;

public class CategoryOccupancyDto {

    private String category;
    private int totalSeats;
    private int bookedSeats;
    private int heldSeats;
    private int availableSeats;
    private double revenue;

    public CategoryOccupancyDto() { super(); }

    public CategoryOccupancyDto(String category) {
        super();
        this.category = category;
    }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(int bookedSeats) { this.bookedSeats = bookedSeats; }

    public int getHeldSeats() { return heldSeats; }
    public void setHeldSeats(int heldSeats) { this.heldSeats = heldSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public double getRevenue() { return revenue; }
    public void setRevenue(double revenue) { this.revenue = revenue; }
}