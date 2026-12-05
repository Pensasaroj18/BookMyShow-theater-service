package com.alpha.theaterservice.dto;

import java.util.List;

public class RowLayoutDto {

    private String rowName;
    private String category;
    private double price;
    private List<SeatResponseDto> seats;

    public RowLayoutDto() { super(); }

    public String getRowName() { return rowName; }
    public void setRowName(String rowName) { this.rowName = rowName; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public List<SeatResponseDto> getSeats() { return seats; }
    public void setSeats(List<SeatResponseDto> seats) { this.seats = seats; }
}