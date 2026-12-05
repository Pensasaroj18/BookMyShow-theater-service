package com.alpha.theaterservice.dto;

import java.util.List;

public class FreezeSeatDto {

    private int customerId;
    private String customerName;
    private int showId;
    private List<String> seatNos;

    public FreezeSeatDto() { super(); }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public List<String> getSeatNos() { return seatNos; }
    public void setSeatNos(List<String> seatNos) { this.seatNos = seatNos; }
}