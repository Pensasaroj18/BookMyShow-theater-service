
package com.alpha.theaterservice.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.alpha.theaterservice.dto.ConfirmTicketDto;
import com.alpha.theaterservice.dto.CreateTheaterDto;
import com.alpha.theaterservice.dto.FreezeSeatDto;
import com.alpha.theaterservice.dto.OccupancyDto;
import com.alpha.theaterservice.dto.ResponseStructure;
import com.alpha.theaterservice.dto.SeatLayoutDto;
import com.alpha.theaterservice.dto.SeatResponseDto;
import com.alpha.theaterservice.dto.ShowDto;
import com.alpha.theaterservice.dto.ShowSummaryDto;
import com.alpha.theaterservice.dto.UpdateShowDto;
import com.alpha.theaterservice.dto.UpdateTheaterDto;
import com.alpha.theaterservice.entity.Movie;
import com.alpha.theaterservice.entity.Seat;
import com.alpha.theaterservice.entity.Show;
import com.alpha.theaterservice.entity.Theater;
import com.alpha.theaterservice.service.AdminService;
import com.alpha.theaterservice.service.TheaterService;

import jakarta.validation.Valid;

@RestController
public class TheaterController {

	@Autowired
	private TheaterService theaterService;
	@Autowired
	private AdminService adminService;

	@PostMapping("/theater/createTheaterAccount")
	public ResponseEntity<ResponseStructure<Theater>> createTheaterAccount(
		@Valid	@RequestBody CreateTheaterDto createTheaterDto) {

		return theaterService.createTheaterAccount(createTheaterDto);
	}

	@GetMapping("/theater/findTheater")
	public ResponseEntity<ResponseStructure<Theater>> findTheaterByid(@RequestParam int id) {

		return theaterService.findTheaterByidt(id);
	}
	
	@PatchMapping("/theater/updateAccount")
	public ResponseEntity<ResponseStructure<Theater>> updateTheaterAccount(
	        @RequestParam int theaterId,
	     @Valid @RequestBody UpdateTheaterDto theaterDto) {

	    return theaterService.updateTheaterAccount(theaterId, theaterDto);
	}

	@DeleteMapping("/theater/deleteTheater")
	public ResponseEntity<ResponseStructure<Theater>> deleteTheater(@RequestParam int id) {

		return theaterService.deleteTheater(id);
	}
	
	@PostMapping("/theater/createNewShow")
	public ResponseEntity<ResponseStructure<Show>> createNewShow(
	    @Valid  @RequestBody ShowDto showDto) {

	    return theaterService.createNewShow(showDto);
	}
	
	@GetMapping("/theater/findShowById")
	public ResponseEntity<ResponseStructure<Show>> findShowById(@RequestParam int id) {
	    return theaterService.findShowById(id);
	}
	
	@GetMapping("/theater/findAllShows")
	public ResponseEntity<ResponseStructure<List<Show>>> findAllShows() {

	    return theaterService.findAllShows();
	}
	// Find Shows By Date
	@GetMapping("/theater/show/findByDate")
	public ResponseEntity<ResponseStructure<List<Show>>> findShowsByDate(
	        @RequestParam int theaterId,
	        @RequestParam Date date) {

	    return theaterService.findShowsByDate(theaterId, date);
	}
	// Find Shows By Movie
	@GetMapping("/theater/show/findByMovie")
	public ResponseEntity<ResponseStructure<List<Show>>> findShowsByMovie( @RequestParam int theaterId,@RequestParam String movie) {
	    return theaterService.findShowsByMovie(theaterId, movie);
	}
	// Find Shows By Screen
	@GetMapping("/theater/show/findByScreen")
	public ResponseEntity<ResponseStructure<List<Show>>> findShowsByScreen(@RequestParam int theaterId,@RequestParam int screenNo) {
	    return theaterService.findShowsByScreen(theaterId, screenNo);
	}
	// Get Complete Show Details
	@GetMapping("/theater/show/getShowDetails")
	public ResponseEntity<ResponseStructure<Show>> getShowDetails( @RequestParam int theaterId,
			@RequestParam int showId) {
	    return theaterService.getShowDetails(theaterId, showId);
	}
	
	
	@PutMapping("/theater/updateShow")
	public ResponseEntity<ResponseStructure<Show>> updateShow(@Valid @RequestBody UpdateShowDto updateShowDto) {
	    return theaterService.updateShow(updateShowDto);
	}
	
	@DeleteMapping("/theater/deleteShow")
	public ResponseEntity<ResponseStructure<Show>> deleteShow(@RequestParam int showId, @RequestParam int theaterId) {
		return theaterService.deleteShow(showId,theaterId);
	}
	
	@GetMapping("/findMovieByTitle")
	public ResponseEntity<ResponseStructure<List<Movie>>> findMovieByTitle(@RequestParam String title) {

	    return theaterService.findMovieByTitle(title);
	}
	
	@GetMapping("/buyTicket")
	public ResponseEntity<ResponseStructure<List<Show>>> buyTickets(
	        @RequestParam String movie,
	        @RequestParam String language,
	        @RequestParam Date date) {

	    return theaterService.buyTickets(movie, language, date);
	}
	
	@GetMapping("/selectSeat")
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> selectSeat(@RequestParam int showId) {
	    return theaterService.findSeatsByShowId(showId);
	}

	// for customer service: hold the seats
	@PostMapping("/theater/freezeSeats")
	public ResponseEntity<ResponseStructure<ConfirmTicketDto>> freezeSeats(@RequestBody FreezeSeatDto freezeSeatDto) {
	    return theaterService.freezeSeats(freezeSeatDto);
	}

	// for customer service: book the seats after payment
	@PostMapping("/theater/confirmSeats")
	public ResponseEntity<ResponseStructure<ConfirmTicketDto>> confirmSeats(@RequestParam("cust_id") int custId) {
	    return theaterService.confirmSeats(custId);
	}
	// for customer service: release held seats
	@PostMapping("/theater/releaseSeats")
	public ResponseEntity<ResponseStructure<String>> releaseSeats(@RequestParam("cust_id") int custId) {
	    return theaterService.releaseSeats(custId);
	}
	
	// for customer service: free the seats of a cancelled ticket
	@PostMapping("/theater/cancelSeats")
	public ResponseEntity<ResponseStructure<String>> cancelSeats(@RequestBody FreezeSeatDto freezeSeatDto) {
	    return theaterService.cancelSeats(freezeSeatDto);
	}
	
	@GetMapping("/theater/show/getAllShows")
	public ResponseEntity<ResponseStructure<List<ShowSummaryDto>>> getAllShows(
	        @RequestParam int theaterId,
	        @RequestParam(required = false) Date date) {
	    return theaterService.getAllShows(theaterId, date);
	}

	@PatchMapping("/theater/show/updateStatus")
	public ResponseEntity<ResponseStructure<ShowSummaryDto>> updateShowStatus(
	        @RequestParam int theaterId,
	        @RequestParam int showId,
	        @RequestParam String status) {
	    return theaterService.updateShowStatus(theaterId, showId, status);
	}

	@GetMapping("/theater/show/occupancy")
	public ResponseEntity<ResponseStructure<OccupancyDto>> getOccupancy(@RequestParam int showId) {
	    return theaterService.getOccupancy(showId);
	}
	
	@GetMapping("/theater/show/seatLayout")
	public ResponseEntity<ResponseStructure<SeatLayoutDto>> getSeatLayout(@RequestParam int showId) {
	    return theaterService.getSeatLayout(showId);
	}

	@GetMapping("/theater/show/bookedSeats")
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> getBookedSeats(@RequestParam int showId) {
	    return theaterService.getBookedSeats(showId);
	}

	@GetMapping("/theater/show/lockedSeats")
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> getLockedSeats(@RequestParam int showId) {
	    return theaterService.getLockedSeats(showId);
	}

	@GetMapping("/theater/show/seatStatus")
	public ResponseEntity<ResponseStructure<List<SeatResponseDto>>> getSeatStatus(
	        @RequestParam int showId,
	        @RequestParam(required = false) String status) {
	    return theaterService.getSeatStatus(showId, status);
	}
	
	@GetMapping("/theater/findAllTheaters")
	public ResponseEntity<ResponseStructure<List<Theater>>> findAllTheaters(
	        @RequestParam(required = false) String city) {
	    return theaterService.findAllTheaters(city);
	}

	@PatchMapping("/theater/updateStatus")
	public ResponseEntity<ResponseStructure<Theater>> updateTheaterStatus(
	        @RequestParam int theaterId,
	        @RequestParam String status) {
	    return theaterService.updateTheaterStatus(theaterId, status);
	}
}
