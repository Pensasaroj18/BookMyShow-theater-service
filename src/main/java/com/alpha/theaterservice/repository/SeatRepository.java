package com.alpha.theaterservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.theaterservice.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Integer> {

    List<Seat> findByShow_IdOrderByIdAsc(int showId);

    List<Seat> findByShow_IdAndSeatNoIn(int showId, List<String> seatNos);
    boolean existsByShow_IdAndStatus(int showId, String status);
}