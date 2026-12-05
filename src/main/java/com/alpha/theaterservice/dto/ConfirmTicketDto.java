package com.alpha.theaterservice.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ConfirmTicketDto {

    private int customerId;
    private String customerName;
    private int showId;
    private String movieName;
    private String language;
    private int screenNo;
    private LocalDate date;
    private LocalTime time;
    private int theaterId;
    private String theaterName;
    private List<String> seatNos;
    private double totalAmount;

    public ConfirmTicketDto() { super(); }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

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

    public int getTheaterId() { return theaterId; }
    public void setTheaterId(int theaterId) { this.theaterId = theaterId; }

    public String getTheaterName() { return theaterName; }
    public void setTheaterName(String theaterName) { this.theaterName = theaterName; }

    public List<String> getSeatNos() { return seatNos; }
    public void setSeatNos(List<String> seatNos) { this.seatNos = seatNos; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}