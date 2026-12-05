package com.alpha.theaterservice.dto;

public class SeatResponseDto {

    private int id;
    private String seatNo;
    private String category;
    private double price;
    private String status;   // AVAILABLE, FREEZE, BOOKED

    public SeatResponseDto() { super(); }

    public SeatResponseDto(int id, String seatNo, String category, double price, String status) {
        super();
        this.id = id;
        this.seatNo = seatNo;
        this.category = category;
        this.price = price;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSeatNo() { return seatNo; }
    public void setSeatNo(String seatNo) { this.seatNo = seatNo; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}