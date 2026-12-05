package com.alpha.theaterservice.dto;

import java.util.List;

public class SeatLayoutDto {

    private int showId;
    private int totalSeats;
    private int availableSeats;
    private int bookedSeats;
    private int lockedSeats;
    private List<RowLayoutDto> rows;

    public SeatLayoutDto() { super(); }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public int getBookedSeats() { return bookedSeats; }
    public void setBookedSeats(int bookedSeats) { this.bookedSeats = bookedSeats; }

    public int getLockedSeats() { return lockedSeats; }
    public void setLockedSeats(int lockedSeats) { this.lockedSeats = lockedSeats; }

    public List<RowLayoutDto> getRows() { return rows; }
    public void setRows(List<RowLayoutDto> rows) { this.rows = rows; }
}