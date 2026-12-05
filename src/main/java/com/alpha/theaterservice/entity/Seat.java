package com.alpha.theaterservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String seatNo; // A1, A2, B1, B2
    private String category;   //silver , gold , dimond
    private double price;
    private String status;     // AVAILABLE, BOOKED

    @ManyToOne
    @JsonIgnore
    private Show show;

    public Seat() {
        super();
    }

	public Seat(String seatNo, String category, double price, String status, Show show) {
		super();
		this.seatNo = seatNo;
		this.category = category;
		this.price = price;
		this.status = status;
		this.show = show;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSeatNo() {
		return seatNo;
	}

	public void setSeatNo(String seatNo) {
		this.seatNo = seatNo;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Show getShow() {
		return show;
	}

	public void setShow(Show show) {
		this.show = show;
	}

   
}