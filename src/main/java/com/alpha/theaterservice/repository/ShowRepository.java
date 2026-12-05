package com.alpha.theaterservice.repository;

import java.sql.Date;
import java.sql.Time;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.theaterservice.entity.Show;
@Repository
public interface ShowRepository extends JpaRepository<Show, Integer> {
	
	Optional<Show> findByDateAndTimeAndScreenNoAndTheater_Id(
	        Date date, Time time, int screenNo, int theaterId);
	
	Optional<Show> findByDateAndTimeAndScreenNoAndTheater_IdAndIdNot(
	        Date date, Time time, int screenNo, int theaterId, int id);

	List<Show> findByMovie_TitleContainingIgnoreCaseAndLanguageIgnoreCaseAndDate(
	        String title, String language, java.sql.Date date);

	List<Show> findByTheater_IdAndDate(int theaterId, Date date);

	List<Show> findByTheater_IdAndMovie_TitleContainingIgnoreCase(
	        int theaterId, String title);

	List<Show> findByTheater_IdAndScreenNo(int theaterId, int screenNo);

	Optional<Show> findByIdAndTheater_Id(int showId, int theaterId);
	
	List<Show> findByTheater_IdOrderByDateAscTimeAsc(int theaterId);

	List<Show> findByTheater_IdAndDateOrderByTimeAsc(int theaterId, java.sql.Date date);
	
	boolean existsByMovie_Id(int movieId);

}
